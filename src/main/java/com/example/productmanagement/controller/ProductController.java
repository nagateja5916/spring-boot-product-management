
package com.example.productmanagement.controller;

import com.example.productmanagement.model.ProductResponse;
import com.example.productmanagement.model.ProductRequest;
import com.example.productmanagement.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Welcome to Product Management API";
    }

    @GetMapping("/products/{id}")
    public ProductResponse getProductById(@PathVariable int id) {
        return productService.getProductById(id);
    }

    @GetMapping("/product")
    public ProductResponse getProduct() {
        return productService.getProductById(101);
    }

//    @GetMapping("/products")
//    public String getProductsByCategory(
//            @RequestParam String category) {
//
//        return "Category: " + category;
//    }

    @GetMapping("/products")
    public List<ProductResponse> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/header")
    public String getHeader(
            @RequestHeader("User-Agent") String userAgent) {

        return "Your browser information: " + userAgent;
    }

    @GetMapping("/request-info")
    public String getRequestInfo(
            @RequestHeader("User-Agent") String userAgent,
            @RequestHeader("Accept") String accept) {

        return "User Agent: " + userAgent
                + ", Accept: " + accept;
    }


    @PostMapping("/products")
    public ProductResponse createProduct(
            @Valid @RequestBody ProductRequest request) {

        return productService.createProduct(request);
    }
    @PutMapping("/products/{id}")
    public ProductResponse updateProduct(
            @PathVariable int id,
            @Valid @RequestBody ProductRequest request) {

        return productService.updateProduct(id, request);
    }
}
