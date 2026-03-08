package com.payments.Businessserviceimp;

import org.springframework.stereotype.Service;

import com.payments.Businessservice.BusinessValidator;
import com.payments.pojo.CreatePaymentReq;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class Validatorrule1 implements BusinessValidator{

	@Override
	public void ValidatePayment(CreatePaymentReq createPaymentReq) {
		String firstname=createPaymentReq.getUser().getFirstname();
		if(firstname.contains("hello")) {
			throw new RuntimeException("First name include some greeting");
		}
		log.info("validator one is passed");
		
	}

}
