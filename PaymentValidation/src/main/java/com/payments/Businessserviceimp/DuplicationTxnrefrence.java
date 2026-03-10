package com.payments.Businessserviceimp;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.payments.Businessservice.BusinessValidator;
import com.payments.entity.MerchantPaymentRequest;
import com.payments.exception.PaymentException;
import com.payments.exception.ValidationErrorCode;
import com.payments.pojo.CreatePaymentReq;
import com.payments.repointer.MerchantReferencerepo;
import com.payments.util.UtilJsonUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class DuplicationTxnrefrence implements BusinessValidator{
	
	private final MerchantReferencerepo merchantReferencerepo;
	
	private final UtilJsonUtil jsonUtil;

	@Override
	public void ValidatePayment(CreatePaymentReq createPaymentReq) {
		
		MerchantPaymentRequest entity=new MerchantPaymentRequest();
		entity.setEndUserID(createPaymentReq.getUser().getEndUserID());
		entity.setMerchantTxnReference(createPaymentReq.getPayment().getMerchantTxnRef());
		entity.setTransactionRequest(jsonUtil.convertObjectToJson(entity));
		
		int response=merchantReferencerepo.merchantrefernce(entity);
		if(response==-1) {
			throw new PaymentException(ValidationErrorCode.DUPLICATION_KEY.getCode(),
                    ValidationErrorCode.DUPLICATION_KEY.getDefaultMessage(),
                    HttpStatus.BAD_GATEWAY);

		}
		log.info("validator one is passed");
		
	}

}
