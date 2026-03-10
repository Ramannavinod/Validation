package com.payments.repointerimpl;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.payments.entity.MerchantPaymentRequest;
import com.payments.exception.PaymentException;
import com.payments.exception.ValidationErrorCode;
import com.payments.repointer.MerchantReferencerepo;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Repository
@Slf4j
@RequiredArgsConstructor
public class MerchantRefrencerepoimpl implements MerchantReferencerepo {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    @Override
    public int merchantrefernce(MerchantPaymentRequest merchantPaymentRequest) {

        String sql = "INSERT INTO validations.merchant_payment_request "
                + "(endUserID, merchantTxnReference, transactionRequest) "
                + "VALUES (:endUserID, :merchantTxnReference, :transactionRequest)";

        MapSqlParameterSource param = new MapSqlParameterSource();
        param.addValue("endUserID", merchantPaymentRequest.getEndUserID());
        param.addValue("merchantTxnReference", merchantPaymentRequest.getMerchantTxnReference());
        param.addValue("transactionRequest", merchantPaymentRequest.getTransactionRequest());

        KeyHolder keyHolder = new GeneratedKeyHolder();

        try {

            log.info("Starting insert for merchantTxnReference: {}", merchantPaymentRequest.getMerchantTxnReference());

            jdbcTemplate.update(sql, param, keyHolder, new String[]{"id"});

            Number key = keyHolder.getKey();

            if (key != null) {
               int primaryKey = key.intValue();
                log.info("Record inserted successfully. Generated Primary Key: {}", primaryKey);
                return primaryKey;
            }

            log.warn("Insert completed but generated primary key is NULL");
            throw new PaymentException(ValidationErrorCode.PRIMARY_KEY_NOT_GENERATED.getCode(),
            		                    ValidationErrorCode.PRIMARY_KEY_NOT_GENERATED.getDefaultMessage(),
            		                    HttpStatus.INTERNAL_SERVER_ERROR);

        } catch (DuplicateKeyException e) {

            log.error("Error occurred while inserting merchant payment request", e);
            return -1;
        }
    }
}