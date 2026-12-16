package com.inventory.api.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

@Schema(description = "Request model used to create or update a product")
public class ProductRequestDTO {

    @Schema(
        description = "Product name",
        example = "Mechanical Keyboard",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank
    private String name;

    @Schema(
        description = "Product sku",
        example = "MON-002",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank
    private String sku;

    @Schema(
        description = "Product price",
        example = "700.42",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull
    @DecimalMin("0.01")
    private BigDecimal price;

    @Schema(
        description = "Product available stock",
        example = "5",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull
    @PositiveOrZero
    private Integer stock;


    public ProductRequestDTO(){

    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }


    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    
    
}
