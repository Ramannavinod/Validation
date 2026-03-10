package com.payments.entity;



import java.sql.Timestamp;

import lombok.Data;

@Data
public class MerchantPaymentRequest {

    private Integer id;
    private String endUserID;
    private String merchantTxnReference;
    private String transactionRequest;
    private Timestamp creationDate;

}
