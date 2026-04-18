package com.egin.strategy;

import com.egin.model.enums.PaymentType;
import com.egin.model.requests.CreditCardPaymentRequest;

public class CreditCardPaymentStrategy implements PaymentStrategy<CreditCardPaymentRequest> {

    @Override
    public void pay(CreditCardPaymentRequest request) {
        System.out.println("Processing credit card payment for amount: " + request.getAmount());
        System.out.println("Card holder: " + request.getCardHolderName());
        System.out.println("Payment completed successfully");
    }

    @Override
    public PaymentType getPaymentType() {
        return PaymentType.CREDIT_CARD;
    }
}
