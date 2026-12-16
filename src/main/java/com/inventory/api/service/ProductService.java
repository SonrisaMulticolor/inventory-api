package com.inventory.api.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.inventory.api.dto.ProductRequestDTO;
import com.inventory.api.dto.ProductResponseDTO;
import com.inventory.api.entity.Product;
import com.inventory.api.exception.ProductNotFoundException;
import com.inventory.api.mapper.ProductMapper;
import com.inventory.api.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository, ProductMapper productMapper){

        this.productRepository = productRepository;
        this.productMapper = productMapper;

    }

    public String getMessage(){
        return "Product service is working";
    }

    public ProductResponseDTO createProduct(ProductRequestDTO productReq){

        Product product = productMapper.toEntity(productReq);

        Product newProduct = productRepository.save(product);

        return productMapper.toResponseDTO(newProduct);

    }

    public Page<ProductResponseDTO> getAllProducts(Pageable pageable){

        Page<ProductResponseDTO> products = this.productRepository
                                    .findAll(pageable)
                                    .map(this.productMapper::toResponseDTO);

        return products;

    }

    public ProductResponseDTO getProductById(Long id){

        Product product = this.productRepository.findById(id)
                            .orElseThrow(() ->  new ProductNotFoundException("Product not found with id: " + id));

        return this.productMapper.toResponseDTO(product);
        
    }

    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO product){

        Product updated = this.productRepository.findById(id)
                            .orElseThrow(() ->  new ProductNotFoundException("Product not found with id: " + id));

        updated.setName(product.getName());
        updated.setPrice(product.getPrice());
        updated.setSku(product.getSku());
        updated.setStock(product.getStock());

        return productMapper.toResponseDTO(productRepository.save(updated));

    }

    public void deleteProduct(Long id){

        Product deleted = this.productRepository.findById(id)
                            .orElseThrow(() ->  new ProductNotFoundException("Product not found with id: " + id));

        this.productRepository.delete(deleted);

    }
    
}
