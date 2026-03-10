package com.payments.serviceinter;

import com.payments.pojo.CreatePaymentReq;

import jakarta.validation.Valid;

public interface PaymentServiceinter {
	String createPayment(@Valid CreatePaymentReq createPaymentReq, String hmacSignature);



}
