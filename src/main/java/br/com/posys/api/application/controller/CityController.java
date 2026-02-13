package br.com.posys.api.application.controller;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.com.posys.api.application.assembler.DtoAssembler;
import br.com.posys.api.application.assembler.city.CityAssembler;
import br.com.posys.api.application.dto.city.CityDTO;
import br.com.posys.api.application.input.city.CityRequest;
import br.com.posys.api.domain.exception.BadRequestException;
import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.model.City;
import br.com.posys.api.service.CityService;
import br.com.posys.api.openapi.controller.CityControllerOpenApi;

@RestController
@RequestMapping("/api/cities")
public class CityController implements CityControllerOpenApi {
    private final CityService service;
    private final DtoAssembler<City, CityDTO> cityDtoAssembler;
    private final CityAssembler cityAssembler;

    public CityController(CityService service, DtoAssembler<City, CityDTO> cityDtoAssembler, CityAssembler cityAssembler) {
        this.service = service;
        this.cityDtoAssembler = cityDtoAssembler;
        this.cityAssembler = cityAssembler;
    }

    @GetMapping
    @Override
    public ResponseEntity<List<CityDTO>> list() {
        return ResponseEntity.ok(cityDtoAssembler.toCollectionDto(service.list(), CityDTO.class));
    }

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<CityDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(cityDtoAssembler.toModel(service.getById(id), CityDTO.class));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Override
    public ResponseEntity<CityDTO> save(@RequestBody @Valid CityRequest city) {
        City body;

        try {
            body = service.save(cityAssembler.toDomainObject(city));
        } catch (EntityNotFoundException e) {
            throw new BadRequestException(e.getMessage());
        }

        var location = URI.create(String.format("/api/cities/%s", body.getId()));
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    @Override
    public ResponseEntity<CityDTO> update(@PathVariable Long id, @RequestBody @Valid CityRequest city) {
        var entity = service.getById(id);
        cityAssembler.copyToDomainObject(city, entity);
        return ResponseEntity.ok(cityDtoAssembler.toModel(service.update(id, entity), CityDTO.class));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Override
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
