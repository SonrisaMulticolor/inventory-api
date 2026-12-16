package com.inventory.api.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.api.entity.Product;


public interface ProductRepository extends JpaRepository<Product, Long>{
    


}
