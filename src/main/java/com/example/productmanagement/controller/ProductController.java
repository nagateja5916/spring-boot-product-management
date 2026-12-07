package com.example.productmanagement.controller;

import com.example.productmanagement.exception.ProductNotFoundException;
import com.example.productmanagement.model.Product;
import com.example.productmanagement.model.ProductRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {
    @GetMapping("/hello")
    public String sayHello(){
        return "Welcome to Product Management API";
    }

    @GetMapping("/products/{id}")
    public String getProductById(@PathVariable int id) {
        if(id!=101){
            throw new ProductNotFoundException("product not found with ID: "+id);
        }
        return "Product found with ID: " + id;
    }


    @GetMapping("/product")
    public Product getProduct(){
        Product product = new Product(
                101,
                "Laptop",
                1200.0,
                "Electronics"
        );
        return product;
   }
    @GetMapping("/products")
    public String getProductsByCategory(
            @RequestParam String category) {

        return "Category: " + category;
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
    public String createProduct(
            @Valid @RequestBody ProductRequest request) {

        return "Product created successfully: " + request.getName();
    }



}
