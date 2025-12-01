package com.example.product.Dto;

import com.example.product.Entity.Product;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductRequest {
    private Integer id;
    @NotEmpty(message = "Product Name cannot be empty")
    private String name;
    @Min(value = 1, message = "Price should be at least 1")
    private Integer price;
    @Positive(message = "Available quantity should be positive")
    private Integer availableQuantity;
    @NotEmpty(message = "Category cannot be empty")
    private String category;


    public static Product toEntity(ProductRequest dto) {
        if (dto == null) return null;
        return Product.builder()
                .id(dto.getId())
                .name(dto.getName())
                .category(dto.getCategory())
                .price(dto.getPrice())
                .availableQuantity(dto.getAvailableQuantity())
                .build();
    }

    public static ProductRequest fromEntity(Product entity) {
        if (entity == null) return null;
        return ProductRequest.builder()
                .id(entity.getId())
                .name(entity.getName())
                .category(entity.getCategory())
                .price(entity.getPrice())
                .availableQuantity(entity.getAvailableQuantity())
                .build();
    }
}
