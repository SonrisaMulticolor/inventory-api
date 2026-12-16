package com.inventory.api.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.data.domain.Sort;

import com.inventory.api.dto.ProductRequestDTO;
import com.inventory.api.dto.ProductResponseDTO;
import com.inventory.api.exception.ApiErrorResponse;
import com.inventory.api.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(
    name = "Products",
    description = "Endpoints for product management"
)
@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @Operation(
        summary = "Get API message",
        description = "Get test message"
    )
    @GetMapping("/message")
    public String getMessage(){

        return productService.getMessage();
        
    }

    @Operation(
        summary = "Create a product",
        description = "Registers a new product in the inventory"
    )
    @ApiResponses(
        value = {
            @ApiResponse(responseCode = "201", description = "Product created successfully"),
            @ApiResponse(
                responseCode = "400", 
                description = "Invalid product data", 
                content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                responseCode = "409", 
                description = "Product SKU already exists", 
                content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
        }
    )
    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO productReq){

        ProductResponseDTO savedProduct = productService.createProduct(productReq);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedProduct);

    }
    
    @Operation(
        summary = "Get all products",
        description = "Retrieves products using pagination and optional sorting"
    )
    @ApiResponses(
        value = {
            @ApiResponse(responseCode = "200", description = "Products retrieved successfully")
        }
    )
    @GetMapping
    public ResponseEntity<Page<ProductResponseDTO>> getAllProducts(
        @PageableDefault(page = 0, size = 10, sort = "name", direction = Sort.Direction.ASC)
        Pageable pageable
    ){
        
        Page<ProductResponseDTO> products = productService.getAllProducts(pageable);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(products);

    }

    @Operation(
        summary = "Get a product by ID",
        description = "Get a specific product based on the id"
    )
    @ApiResponses(
        value = {
            @ApiResponse(responseCode = "200", description = "Product retrieved successfully"),
             @ApiResponse(
                responseCode = "404", 
                description = "Product not found", 
                content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
        }
    )
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable long id){

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(productService.getProductById(id));

    }

    @Operation(
        summary = "Update a product",
        description = "Replaces the product information identified by the given ID"
    )
    @ApiResponses(
        value = {
            @ApiResponse(responseCode = "200", description = "Product updated successfully"),
            @ApiResponse(
                responseCode = "404", 
                description = "Product not found", 
                content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                responseCode = "400", 
                description = "Invalid product data", 
                content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            ),
            @ApiResponse(
                responseCode = "409", 
                description = "Product SKU already exists", 
                content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
        }
    )
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(
        @PathVariable long id, 
        @Valid @RequestBody ProductRequestDTO productReq
    ){

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(productService.updateProduct(id, productReq));

    }

    @Operation(
        summary = "Delete a product",
        description = "Delete a product from inventory"
    )
    @ApiResponses(
        value = {
            @ApiResponse(responseCode = "204", description = "Product deleted successfully"),
            @ApiResponse(
                responseCode = "404", 
                description = "Product not found", 
                content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))
            )
        }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable long id){

        this.productService.deleteProduct(id);

        return ResponseEntity.noContent().build();

    }

}
