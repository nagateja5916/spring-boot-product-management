
package com.example.productmanagement.service;

import com.example.productmanagement.exception.ProductNotFoundException;
import com.example.productmanagement.model.ProductEntity;
import com.example.productmanagement.model.ProductRequest;
import com.example.productmanagement.model.ProductResponse;
import com.example.productmanagement.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // GET product by ID
    public ProductResponse getProductById(int id) {

        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with ID: " + id
                        )
                );

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice()
        );
    }

    // CREATE product
    public ProductResponse createProduct(ProductRequest request) {

        ProductEntity product = new ProductEntity(
                request.getName(),
                request.getPrice(),
                request.getCategory()
        );

        ProductEntity savedProduct = productRepository.save(product);

        return new ProductResponse(
                savedProduct.getId(),
                savedProduct.getName(),
                savedProduct.getPrice()
        );
    }
    public List<ProductResponse> getAllProducts() {

        List<ProductEntity> products = productRepository.findAll();

        return products.stream()
                .map(product -> new ProductResponse(
                        product.getId(),
                        product.getName(),
                        product.getPrice()
                ))
                .toList();
    }
    // Update product
    public ProductResponse updateProduct(int id, ProductRequest request) {

        // 1. Find existing product by ID
        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with ID: " + id
                        )
                );

        // 2. Update existing product fields
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setCategory(request.getCategory());

        // 3. Save updated product
        ProductEntity updatedProduct = productRepository.save(product);

        // 4. Convert Entity into Response DTO
        return new ProductResponse(
                updatedProduct.getId(),
                updatedProduct.getName(),
                updatedProduct.getPrice()
        );
    }
}
