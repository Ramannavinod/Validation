package com.payments.Businessservice;

import com.payments.pojo.CreatePaymentReq;

public interface BusinessValidator {
	void ValidatePayment(CreatePaymentReq createPaymentReq);

}
