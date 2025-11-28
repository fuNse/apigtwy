package com.spring.demo.dto;

import lombok.Data;

@Data
public class RequestDTO {
    private String cardNumber;
    private String paymentId;
    private String cardHolder;
    private String cardExpiration;
    private String cardCvv;
    private double amount;
    private String currency;
    private String description;
}
