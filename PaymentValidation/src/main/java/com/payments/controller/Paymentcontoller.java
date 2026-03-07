package com.payments.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payments.pojo.CreatePaymentReq;
import com.payments.serviceimp.PaymentServiceimpl;
import com.payments.serviceinter.PaymentServiceinter;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/v1/payments")
@Slf4j
@RequiredArgsConstructor
public class Paymentcontoller {
    private final PaymentServiceinter paymentServiceinter;
	
	@PostMapping
	public String createpayment(@Valid @RequestBody CreatePaymentReq createpayment) {
		log.info("CreatePayment:"+createpayment);
		String response=paymentServiceinter.createPayment(createpayment);
		log.info("Sucessfull payment is coming from service");
		return response;
		
	}

}
