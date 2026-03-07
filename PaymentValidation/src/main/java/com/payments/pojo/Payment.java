package com.payments.pojo;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class Payment {

    @NotBlank(message = "Currency is required")
    private String currency;

    @Min(value = 1, message = "Amount must be greater than 0")
    private Long amount;

    @NotBlank(message = "Brand name is required")
    private String brandName;

    @NotBlank(message = "Locale is required")
    private String locale;

    @NotBlank(message = "Country is required")
    private String country;

    @NotBlank(message = "MerchantTxnRef is required")
    private String merchantTxnRef;

    @NotBlank(message = "Payment method is required")
    private String paymentMethod;

    @NotBlank(message = "Provider is required")
    private String provider;

    @NotBlank(message = "Payment type is required")
    private String paymentType;

    @NotBlank(message = "Success URL is required")
    private String successUrl;

    @NotBlank(message = "Cancel URL is required")
    private String cancelUrl;

    @Valid
    @NotEmpty(message = "At least one line item is required")
    private List<LineItem> lineItems;
}