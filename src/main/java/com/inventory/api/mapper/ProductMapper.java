package com.inventory.api.mapper;

import org.springframework.stereotype.Component;

import com.inventory.api.dto.ProductRequestDTO;
import com.inventory.api.dto.ProductResponseDTO;
import com.inventory.api.entity.Product;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequestDTO productRequestDTO){

        Product product = new Product(
            productRequestDTO.getName(),
            productRequestDTO.getSku(),
            productRequestDTO.getPrice(),
            productRequestDTO.getStock()
        );

        return product;

    }

    public ProductResponseDTO toResponseDTO(Product product){

        ProductResponseDTO pResponseDTO = new ProductResponseDTO(
            product.getId(), 
            product.getName(), 
            product.getSku(), 
            product.getPrice(), 
            product.getStock());


        return pResponseDTO;

    }
    
}
