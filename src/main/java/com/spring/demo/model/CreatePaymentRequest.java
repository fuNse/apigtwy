package com.spring.demo.model;

import org.hibernate.validator.constraints.CreditCardNumber;

import com.spring.demo.dto.RequestDTO;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;
import com.spring.demo.enums.CurrencyEnum;
import com.spring.demo.enums.ValidEnum;

@Data
public class CreatePaymentRequest {
    @Schema(description = "Card Number", requiredMode = Schema.RequiredMode.REQUIRED)
    @CreditCardNumber(message = "Invalid Card Number")
    private String cardNumber;

    @Schema(description = "Payment ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @Pattern(regexp = "^[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$", message = "Invalid Payment ID format")
    private String paymentId;

    @Schema(description = "Card Holder", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String cardHolder;

    @Schema(description = "Card Expiration", requiredMode = Schema.RequiredMode.REQUIRED)
    private String cardExpiration;

    @Schema(description = "Card CVV", requiredMode = Schema.RequiredMode.REQUIRED)
    @Pattern(regexp = "^\\d{3}$", message = "Invalid CVV format")
    private String cardCvv;

    @Schema(description = "Amount", requiredMode = Schema.RequiredMode.REQUIRED)
    @Min(value = 0, message = "Amount must be greater than 0")
    @Max(value = 999, message = "Amount must be less than 999")
    private double amount;

    @Schema(description = "Currency", requiredMode = Schema.RequiredMode.REQUIRED)
    @ValidEnum(enumClass = CurrencyEnum.class, message = "Invalid Currency")
    private String currency;

    @Schema(description = "Description", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String description;

    public RequestDTO toDTO() {
        RequestDTO requestDTO = new RequestDTO();
        requestDTO.setCardNumber(this.cardNumber);
        requestDTO.setPaymentId(this.paymentId);
        requestDTO.setCardHolder(this.cardHolder);
        requestDTO.setCardExpiration(this.cardExpiration);
        requestDTO.setCardCvv(this.cardCvv);
        requestDTO.setAmount(this.amount);
        requestDTO.setCurrency(this.currency);
        requestDTO.setDescription(this.description);
        return requestDTO;
    }
}
