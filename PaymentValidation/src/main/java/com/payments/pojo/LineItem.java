package com.payments.pojo;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LineItem {

    @NotBlank(message = "Currency is required")
    private String currency;

    @NotBlank(message = "Product name is required")
    private String productName;

    @NotNull(message = "Unit amount is required")
    @Min(value = 1, message = "Unit amount must be greater than 0")
    private Long unitAmount;

    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;
}