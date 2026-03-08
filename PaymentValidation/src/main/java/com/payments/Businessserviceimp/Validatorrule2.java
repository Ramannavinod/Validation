package com.payments.Businessserviceimp;

import org.springframework.stereotype.Service;

import com.payments.Businessservice.BusinessValidator;
import com.payments.pojo.CreatePaymentReq;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class Validatorrule2 implements BusinessValidator{

	@Override
	public void ValidatePayment(CreatePaymentReq createPaymentReq) {
		String Lastname=createPaymentReq.getUser().getLastname();
		if(Lastname.contains("hello")) {
			throw new RuntimeException("last name include some greeting");
		}
		log.info("validator two is passed");
		
	}

}
