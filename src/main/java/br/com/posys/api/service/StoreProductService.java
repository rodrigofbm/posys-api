package br.com.posys.api.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.List;

import br.com.posys.api.application.input.ProductPhotoRequest;
import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.model.Product;
import br.com.posys.api.domain.model.ProductPhoto;
import br.com.posys.api.domain.model.Store;
import br.com.posys.api.domain.repository.ProductRepository;
import br.com.posys.api.domain.repository.StoreRepository;
import br.com.posys.api.domain.usecase.FileStorage;

@Service
public class StoreProductService {

    private final FileStorage fileStorage;
    private final StoreRepository storeRepository;
    private final ProductRepository productRepository;

    public StoreProductService(FileStorage fileStorage, StoreRepository storeRepository,
                                    ProductRepository productRepository) {
        super();
        this.fileStorage = fileStorage;
        this.storeRepository = storeRepository;
        this.productRepository = productRepository;
    }

    public Product findProductById(Long storeId, Long productId) {
        return productRepository.findFirstByIdAndStoreId(productId, storeId)
                .orElseThrow(() -> new EntityNotFoundException(
                        String.format("Produto de código %d não foi encontrado", productId)
                ));
    }

    public List<Product> findAll(Store store) {
        return productRepository.findAllByStore(store);
    }

    public List<Product> findAllByActiveAndStore(Store store) {
        return productRepository.findAllByActiveAndStore(store);
    }

    public ProductPhoto findProductPhoto(Long storeId, Long productId) {
        var product = findProductById(storeId, productId);
        return productRepository.findPhotoById(storeId, product.getId())
                .orElseThrow(() -> new EntityNotFoundException(
                        String.format("Foto do produto de código %s não encontrada", productId)
                ));
    }

    public FileStorage.CustomFile findProductPhotoFile(Long storeId, Long productId) {
        var photo = findProductPhoto(storeId, productId);
        var file =  fileStorage.get(photo.getFileName());
        file.setContentType(photo.getContentType());
        file.setSize(photo.getContentSize());
        return file;
    }

    @Transactional
    public Long addProduct(Long storeId, Product product) {
        var store = storeRepository.findById(storeId).orElseThrow(() -> new EntityNotFoundException(
                String.format("Loja de código %d não encontrada", storeId)
        ));
        product.setStore(store);
        product = productRepository.save(product);
        return product.getId();
    }

    @Transactional
    public void removeProduct(Long storeId, Long productId) {
        var product = findProductById(storeId, productId);
        productRepository.delete(product);
    }

    public Product updateProduct(Product product) {
        return productRepository.save(product);
    }

    @Transactional
    public ProductPhoto updatePhoto(Long storeId, Long productId, ProductPhotoRequest request) {
        var product = findProductById(storeId, productId);
        var currentPhoto = productRepository.findPhotoById(storeId, product.getId());
        var currentPhotoName = "";
        var photo = request.getPhoto();
        var productPhoto = new ProductPhoto();
        var fileName = fileStorage.generateFileName(photo.getOriginalFilename());

        if (currentPhoto.isPresent()) {
            currentPhotoName = currentPhoto.get().getFileName();
            productRepository.delete(currentPhoto.get());
        }

        productPhoto.setProduct(product);
        productPhoto.setDescription(request.getDescription());
        productPhoto.setCreatedAt(OffsetDateTime.now());
        productPhoto.setContentType(photo.getContentType());
        productPhoto.setContentSize(photo.getSize());
        productPhoto.setFileName(fileName);
        productPhoto.setActive(true);

        var updatedPhoto = productRepository.save(productPhoto);
        productRepository.flush();

        var file = new FileStorage.NewFile();
        file.setFileName(fileName);
        file.setSize(request.getPhoto().getSize());
        file.setContentType(request.getPhoto().getContentType());

        try {
            file.setInputStream(photo.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        fileStorage.replace(currentPhotoName, file);

        return updatedPhoto;
    }

    @Transactional
    public void deleteProductPhoto(Long storeId, Long productId) {
        var photo = findProductPhoto(storeId, productId);
        productRepository.delete(photo);
        productRepository.flush();
        fileStorage.remove(photo.getFileName());
    }
}
