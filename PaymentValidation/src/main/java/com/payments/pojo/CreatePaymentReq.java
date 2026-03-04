package com.payments.pojo;

import java.util.List;

import com.payments.exception.ValidationMessages;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CreatePaymentReq {

    @NotBlank(message = ValidationMessages.SUCCESS_URL_REQUIRED)
    @Pattern(
        regexp = "^(http|https)://.+$",
        message = ValidationMessages.SUCCESS_URL_INVALID
    )
    private String successurl;

    @NotBlank(message = ValidationMessages.CANCEL_URL_REQUIRED)
    @Pattern(
        regexp = "^(http|https)://.+$",
        message = ValidationMessages.CANCEL_URL_INVALID
    )
    private String cancelurl;

    @NotBlank(message = ValidationMessages.MODE_REQUIRED)
    private String mode;

    @NotEmpty(message = ValidationMessages.LINEITEMS_REQUIRED)
    @Valid
    private List<LineItem> lineitems;
}