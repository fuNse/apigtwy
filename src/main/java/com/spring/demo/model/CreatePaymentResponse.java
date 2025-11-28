package com.spring.demo.model;

import lombok.Data;

@Data       
public class CreatePaymentResponse {
    private String paymentId;
    private String status;
    private double amount;
    private String currency;
    private String description; 
}
