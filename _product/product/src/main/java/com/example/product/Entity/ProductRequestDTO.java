package com.example.product.Entity;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ProductRequestDTO {
    @NotEmpty(message = " Product Name cannot be empty")
    String name;
    @Min(value = 1, message = "Price should be at least 1")
    Integer price;
    @Positive(message = "Available quantity should be positive")
    Integer availableQuantity;
    @NotEmpty(message = "Category cannot be empty")
    String category;
}
