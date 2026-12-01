package com.example.productms.services.impl;

import com.example.productms.exception.EntityNotFoundException;
import com.example.productms.models.ProductCreatedEvent;
import com.example.productms.models.ProductStatus;
import com.example.productms.models.dtos.Product.CreateProductDTO;
import com.example.productms.models.dtos.Product.UpdateProductDTO;
import com.example.productms.models.dtos.ProductImage.ProductImageDTO;
import com.example.productms.models.entity.Product;
import com.example.productms.models.entity.ProductImage;
import com.example.productms.repo.ProductRepo;
import com.example.productms.services.IProductService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService implements IProductService {

    @Autowired
    private ModelMapper mapper;
    private final ProductRepo  productRepo;
    private final KafkaTemplate <String, Object> kafkaTemplate;

    @Override
    public Product getProductById(Long id) throws  EntityNotFoundException {
        return productRepo.findById(id).orElseThrow(()->new EntityNotFoundException("Product not found"));
    }

    @Override
    public void updateProduct(Long id, UpdateProductDTO updateProductDTO) throws EntityNotFoundException {
        if(isProductExists(id)){
            Product product = mapper.map(updateProductDTO, Product.class);
            product.setUpdatedAt(LocalDateTime.now());
            productRepo.save(product);
        } else {
            throw new EntityNotFoundException("Product not found");
        }


    }

    @Override
    public void deleteProductById(Long id) throws EntityNotFoundException {
        if(isProductExists(id)){
            productRepo.deleteById(id);
        } else {
            throw new EntityNotFoundException("Product not found");
        }

    }
    @Transactional
    @Override
    public Product createProduct(CreateProductDTO productDTO) {

        Product product = mapper.map(productDTO, Product.class);
        product.setCreatedAt(LocalDateTime.now());
        product.setStatus(ProductStatus.ACTIVE);
        var saved =  productRepo.save(product);
        log.info("Saved product {}", saved.toString());
        var event = new ProductCreatedEvent(saved.getId(), saved.getSku());
        kafkaTemplate.send("product-created", event);
        log.info("Sent product created event {}", saved.toString());
        return product;
    }

    @Override
    public List<Product> getAllProducts() {
        return  productRepo.findAll();
    }

    @Override
    public Boolean isProductExists(Long id) {
        return productRepo.existsById(id);
    }

    @Override
    public void addImage(Long productId, ProductImageDTO imageDTO) {
        Product product = productRepo.findById(productId).orElseThrow(() -> new EntityNotFoundException("Product not found"));
        ProductImage productImage = mapper.map(imageDTO, ProductImage.class);
        product.addImage(productImage);
        productRepo.save(product);

    }


}
