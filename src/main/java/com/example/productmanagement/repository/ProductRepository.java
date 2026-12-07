
package com.example.productmanagement.repository;

import com.example.productmanagement.model.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<ProductEntity, Integer> {

}
