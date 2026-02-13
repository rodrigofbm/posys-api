package br.com.posys.api.application.controller;

import br.com.posys.api.application.assembler.DtoAssembler;
import br.com.posys.api.application.assembler.product.ProductAssembler;
import br.com.posys.api.application.dto.product.ProductDTO;
import br.com.posys.api.application.dto.product.ProductPhotoDTO;
import br.com.posys.api.application.input.ProductPhotoRequest;
import br.com.posys.api.application.input.product.ProductRequest;
import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.model.Product;
import br.com.posys.api.domain.model.ProductPhoto;
import br.com.posys.api.openapi.controller.StoreProductControllerOpenApi;
import br.com.posys.api.service.StoreProductService;
import br.com.posys.api.service.StoreService;

import jakarta.validation.Valid;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/store/{storeId}/products")
public class StoreProductController implements StoreProductControllerOpenApi {

    private final DtoAssembler<Product, ProductDTO> productDtoAssembler;
    private final DtoAssembler<ProductPhoto, ProductPhotoDTO> productPhotoDtoAssembler;
    private final ProductAssembler productAssembler;
    private final StoreService storeService;
    private final StoreProductService service;

    public StoreProductController(
            DtoAssembler<Product, ProductDTO> productDtoAssembler,
            DtoAssembler<ProductPhoto, ProductPhotoDTO> productPhotoDtoAssembler,
            ProductAssembler productAssembler,
            StoreService storeService,
            StoreProductService service) {
        this.productDtoAssembler = productDtoAssembler;
        this.productAssembler = productAssembler;
        this.storeService = storeService;
        this.service = service;
        this.productPhotoDtoAssembler = productPhotoDtoAssembler;
    }

    @GetMapping
    @Override
    public ResponseEntity<List<ProductDTO>> list(@PathVariable Long storeId, @RequestParam(required = false) boolean includeInactive) {
        var store = storeService.getById(storeId);
        List<Product> products;

        if(includeInactive) {
            products = service.findAll(store);
        } else {
            products = service.findAllByActiveAndStore(store);
        }

        return ResponseEntity.ok(productDtoAssembler.toCollectionDto(products, ProductDTO.class));
    }

    @GetMapping("{productId}")
    @Override
    public ResponseEntity<ProductDTO> find(@PathVariable Long storeId, @PathVariable Long productId) {
        storeService.getById(storeId);
        return ResponseEntity
                .ok(productDtoAssembler.toModel(service.findProductById(storeId, productId), ProductDTO.class));
    }

    @GetMapping(value = "{productId}/photo", produces = MediaType.APPLICATION_JSON_VALUE)
    @Override
    public ResponseEntity<ProductPhotoDTO> findProductPhoto(@PathVariable Long storeId, @PathVariable Long productId) {
        storeService.getById(storeId);
        return ResponseEntity
                .ok(productPhotoDtoAssembler.toModel(service.findProductPhoto(storeId, productId), ProductPhotoDTO.class));
    }

    @GetMapping(value = "{productId}/photo", produces = MediaType.ALL_VALUE)
    @Override
    public ResponseEntity<?> findProductPhotoFile(
            @PathVariable Long storeId,
            @PathVariable Long productId, @RequestHeader(name = "accept") String acceptHeader) throws HttpMediaTypeNotAcceptableException {
        storeService.getById(storeId);
        try {
            var file = service.findProductPhotoFile(storeId, productId);
            if (file.hasUrl()) {
                return ResponseEntity.status(HttpStatus.FOUND).header(HttpHeaders.LOCATION, file.getUrl()).build();
            } else {
                var fileMediaType = MediaType.parseMediaType(file.getContentType());
                varifyMediaTypeCompatibility(fileMediaType, acceptHeader);
                return ResponseEntity.ok()
                        .contentType(fileMediaType)
                        .body(new InputStreamResource(file.getFile()));
            }
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    @Override
    public ResponseEntity<?> add(@PathVariable Long storeId, @RequestBody @Valid ProductRequest request) {
        var productId = service.addProduct(storeId, productAssembler.toDomainObject(request));
        var uri = URI.create(String.format("/api/stores/%d/products/%d", storeId, productId));
        return ResponseEntity.created(uri).build();
    }

    @PutMapping("{productId}")
    @Override
    public ResponseEntity<ProductDTO> update(@PathVariable Long storeId, @PathVariable Long productId, @RequestBody @Valid ProductRequest request) {
        storeService.getById(storeId);
        var entity = service.findProductById(storeId, productId);
        productAssembler.copyToDomainObject(request, entity);

        return ResponseEntity.ok(productDtoAssembler.toModel(service.updateProduct(entity), ProductDTO.class));
    }

    @PutMapping(path = "{productId}/update-photo", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Override
    public ResponseEntity<ProductPhotoDTO> uploadPhoto(@PathVariable Long storeId, @PathVariable Long productId, @Valid ProductPhotoRequest request) {
        var entity = service.updatePhoto(storeId, productId, request);
        return ResponseEntity.ok(productPhotoDtoAssembler.toModel(entity, ProductPhotoDTO.class));
    }

    @DeleteMapping("{productId}")
    @Override
    public ResponseEntity<?> remove(@PathVariable Long storeId, @PathVariable Long productId) {
        service.removeProduct(storeId, productId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("{productId}/photo")
    @Override
    public ResponseEntity<?> deleteProductPhoto(@PathVariable Long storeId, @PathVariable Long productId) {
        service.deleteProductPhoto(storeId, productId);
        return ResponseEntity.noContent().build();
    }

    private void varifyMediaTypeCompatibility(MediaType fileMediaType, String acceptHeader) throws HttpMediaTypeNotAcceptableException {
        var acceptableMediaTypes = MediaType.parseMediaTypes(acceptHeader);
        var isAcceptable = acceptableMediaTypes.stream().anyMatch((x) -> x.isCompatibleWith(fileMediaType));

        if(!isAcceptable) {
            throw new HttpMediaTypeNotAcceptableException(acceptableMediaTypes);
        }
    }
}
