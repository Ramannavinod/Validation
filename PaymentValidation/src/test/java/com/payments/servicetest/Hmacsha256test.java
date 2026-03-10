package com.payments.servicetest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.payments.pojo.CreatePaymentReq;
import com.payments.service.HmacSha256;
import com.payments.util.UtilJsonUtil;

import lombok.RequiredArgsConstructor;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class Hmacsha256test {
	

    @Test
    public void testComputeHmacSha256() {
        HmacSha256 hmac = new HmacSha256();
        
        
        
        TestBuilder tb=new TestBuilder();
        CreatePaymentReq request=tb.buildRequest();
        
        String jsonInput = null;
        ObjectMapper om=new ObjectMapper();
        try {
        	jsonInput=om.writeValueAsString(request);
        }
        catch(Exception e) {
        	e.printStackTrace();
        }

        String signature = hmac.computehmacsha256(jsonInput);

        System.out.println("Computed signature: " + signature);

        assertNotNull(signature, "Signature should not be null");
        assertFalse(signature.isEmpty(), "Signature should not be empty");
    }
}