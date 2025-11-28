package com.spring.demo.controller;

import com.spring.demo.dto.RequestDTO;
import com.spring.demo.model.CreatePaymentRequest;
import com.spring.demo.model.CreatePaymentResponse;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payment")
@Slf4j
public class CreateController {

    @PostMapping("/create")
    public ResponseEntity<CreatePaymentResponse> createPayment(@Valid @RequestBody CreatePaymentRequest request) {
        log.info("Entering Create Payment");
        try {
            log.info("Request received: {}", request);
            RequestDTO requestDTO = request.toDTO();

        } catch (Exception e) {
            log.error("Error creating payment", e);
            throw e;
        }
        CreatePaymentResponse response = new CreatePaymentResponse();
        response.setPaymentId(request.getPaymentId());
        response.setAmount(request.getAmount());
        response.setCurrency(request.getCurrency());
        response.setDescription(request.getDescription());
        response.setStatus("SUCCESS");
        log.info("Exiting Create Payment with status {}", response.getStatus());
        return ResponseEntity.ok(response);
    }
}
