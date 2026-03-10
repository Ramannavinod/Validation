package com.payments.servicetest;

import java.util.ArrayList;
import java.util.List;

import com.payments.pojo.CreatePaymentReq;
import com.payments.pojo.LineItem;
import com.payments.pojo.Payment;
import com.payments.pojo.User;

public class TestBuilder {

    public static CreatePaymentReq buildRequest() {

        // -------- User --------
        User user = new User();
        user.setEndUserID("user123123");
        user.setFirstname("John");
        user.setLastname("Doe");
        user.setEmail("john.doe@example.com");
        user.setMobilePhone("+1234567890");

        // -------- LineItem 1 --------
        LineItem item1 = new LineItem();
        item1.setCurrency("EUR");
        item1.setProductName("Phon");
        item1.setUnitAmount(2000);
        item1.setQuantity(1);

        // -------- LineItem 2 --------
        LineItem item2 = new LineItem();
        item2.setCurrency("EUR");
        item2.setProductName("Headphones");
        item2.setUnitAmount(500);
        item2.setQuantity(2);

        // -------- LineItem List --------
        List<LineItem> lineItems = new ArrayList<>();
        lineItems.add(item1);
        lineItems.add(item2);

        // -------- Payment --------
        Payment payment = new Payment();
        payment.setCurrency("USD");
        payment.setAmount(100);
        payment.setBrandName("MyShop");
        payment.setLocale("en-US");
        payment.setCountry("US");
        payment.setMerchantTxnRef("TXN1235569219");
        payment.setPaymentMethod("APM");
        payment.setProvider("STRIPE");
        payment.setPaymentType("SALE");
        payment.setSuccessUrl("https://example.com/success");
        payment.setCancelUrl("https://example.com/cancel");
        payment.setLineItems(lineItems);

        // -------- Final Request --------
        CreatePaymentReq request = new CreatePaymentReq();
        request.setUser(user);
        request.setPayment(payment);

        return request;
    }

}