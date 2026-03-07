package com.payments.pojo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreatePaymentReq {

    @Valid
    @NotNull(message = "User details are required")
    private User user;

    @Valid
    @NotNull(message = "Payment details are required")
    private Payment payment;
}