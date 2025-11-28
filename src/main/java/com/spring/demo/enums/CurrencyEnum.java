package com.spring.demo.enums;

import lombok.Getter;

@Getter
public enum CurrencyEnum {
    USD("United States Dollar"),
    EUR("Euro"),
    GBP("British Pound Sterling"),
    JPY("Japanese Yen"),
    AUD("Australian Dollar"),
    CAD("Canadian Dollar"),
    CHF("Swiss Franc"),
    CNY("Chinese Yuan"),
    SEK("Swedish Krona"),
    NZD("New Zealand Dollar"),
    INR("Indian Rupee"),
    BRL("Brazilian Real"),
    RUB("Russian Ruble"),
    ZAR("South African Rand"),
    SGD("Singapore Dollar"),
    HKD("Hong Kong Dollar"),
    MXN("Mexican Peso"),
    NOK("Norwegian Krone"),
    KRW("South Korean Won"),
    TRY("Turkish Lira");

    private final String description;

    CurrencyEnum(String description) {
        this.description = description;
    }
}
