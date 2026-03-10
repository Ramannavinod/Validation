package com.payments.service;


import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class HmacSha256 {

 public String computehmacsha256( String jsonInput) {
	 log.info(jsonInput);
	String secretKey = "THIS IS MY SECRET";
    String signature=null;

    try {

        // Create SecretKeySpec object from secret key
        SecretKeySpec keySpec = new SecretKeySpec(
                secretKey.getBytes(StandardCharsets.UTF_8),
                "HmacSHA256"
        );

        // Initialize the HMAC-SHA256 Mac instance
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(keySpec);

        // Compute the HMAC-SHA256 signature
        byte[] signatureBytes = mac.doFinal(
                jsonInput.getBytes(StandardCharsets.UTF_8)
        );

        // Encode the signature in Base64
       signature = Base64.getEncoder().encodeToString(signatureBytes);

        System.out.println("HMAC-SHA256 Signature: " + signature);

    } catch (NoSuchAlgorithmException | InvalidKeyException e) {
        e.printStackTrace();
    }
	return signature;
}}

