package com.payments.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payments.pojo.CreatePaymentReq;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/v1/payments")
@Slf4j
public class Paymentcontoller {
	
	@PostMapping
	public CreatePaymentReq createpayment(@Valid @RequestBody CreatePaymentReq createpayment) {
		log.info("CreatePayment:"+createpayment);
		return createpayment;
		
	}

}
