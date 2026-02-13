package br.com.posys.api.application.controller;

import java.lang.reflect.Field;
import java.net.URI;
import java.util.List;
import java.util.Map;

import br.com.posys.api.openapi.controller.StoreControllerOpenApi;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ReflectionUtils;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.SmartValidator;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.posys.api.application.assembler.DtoAssembler;
import br.com.posys.api.application.assembler.RequestAssembler;
import br.com.posys.api.application.assembler.store.StoreAssembler;
import br.com.posys.api.application.common.exception.ValidationException;
import br.com.posys.api.application.dto.store.StoreDTO;
import br.com.posys.api.application.input.store.StoreRequest;
import br.com.posys.api.domain.exception.BadRequestException;
import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.model.Store;
import br.com.posys.api.service.StoreService;

@RestController
@RequestMapping("/api/stores")
public class StoreController implements StoreControllerOpenApi {

    private final StoreService service;
    private final SmartValidator validator;
    private final DtoAssembler<Store, StoreDTO> storeDtoAssembler;
    private final StoreAssembler storeAssembler;
    private final RequestAssembler<Store, StoreRequest> storeRequestAssembler;

    public StoreController(StoreService service, SmartValidator validator,
                                DtoAssembler<Store, StoreDTO> storeDtoAssembler, StoreAssembler storeAssembler,
                                RequestAssembler<Store, StoreRequest> storeRequestAssembler) {
        this.service = service;
        this.validator = validator;
        this.storeDtoAssembler = storeDtoAssembler;
        this.storeAssembler = storeAssembler;
        this.storeRequestAssembler = storeRequestAssembler;
    }

    @GetMapping
    @Override
    public ResponseEntity<List<StoreDTO>> list() {
        return ResponseEntity.ok(storeDtoAssembler.toCollectionDto(service.list(), StoreDTO.class));
    }

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<StoreDTO> getById(@PathVariable Long id) {
        var store = service.getById(id);

        return ResponseEntity.ok(storeDtoAssembler.toModel(store, StoreDTO.class));
    }

    @PostMapping
    @Override
    public ResponseEntity<?> save(@RequestBody @Valid StoreRequest store) {
        Store body;

        try {
            body = service.save(storeAssembler.toDomainObject(store));
        } catch (EntityNotFoundException e) {
            throw new BadRequestException(e.getMessage());
        }

        var location = URI.create(String.format("/api/stores/%s", body.getId()));
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    @Override
    public ResponseEntity<StoreDTO> replace(@PathVariable Long id, @RequestBody @Valid StoreRequest store) {
        var entity = service.getById(id);
        storeAssembler.copyToDomainObject(store, entity);
        return ResponseEntity.ok(storeDtoAssembler.toModel(service.update(id, entity), StoreDTO.class));
    }

    @PutMapping("/{id}/active")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Override
    public void active(@PathVariable Long id) {
        service.active(id);
    }

    @PutMapping("/{id}/open")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Override
    public void open(@PathVariable Long id) {
        service.open(id);
    }

    @PatchMapping("/{id}")
    @Override
    public ResponseEntity<StoreDTO> update(@PathVariable Long id, @RequestBody Map<String, Object> map) {
        var currentStore = service.getById(id);
        var requestClass = storeRequestAssembler.fromDomainObject(currentStore, StoreRequest.class);
        merge(map, requestClass);
        validateRequestBody(requestClass, "store");
        return replace(id, requestClass);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Override
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @DeleteMapping("/{id}/active")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Override
    public void inactive(@PathVariable Long id) {
        service.inactive(id);
    }

    @DeleteMapping("/{id}/open")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Override
    public void close(@PathVariable Long id) {
        service.close(id);
    }

    private void merge(Map<String, Object> from, StoreRequest to) {
        var objectMapper = new ObjectMapper();
        var storeFrom = objectMapper.convertValue(from, StoreRequest.class);

        from.forEach((key, value) -> {
            Field field = ReflectionUtils.findField(StoreRequest.class, key);
            if (field != null) {
                field.setAccessible(true);
                Object newValue = ReflectionUtils.getField(field, storeFrom);
                ReflectionUtils.setField(field, to, newValue);
            }
        });
    }

    private void validateRequestBody(StoreRequest store, String objectName) {
        var bindingResult = new BeanPropertyBindingResult(store, objectName);
        validator.validate(store, bindingResult);

        if(bindingResult.hasErrors()) {
            throw new ValidationException(bindingResult);
        }
    }
}