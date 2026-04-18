package com.egin.strategy;

import com.egin.model.enums.PaymentType;
import com.egin.model.requests.ApplePayPaymentRequest;

public class ApplePayPaymentStrategy implements PaymentStrategy<ApplePayPaymentRequest> {

    @Override
    public void pay(ApplePayPaymentRequest request) {
        System.out.println("Payment started with ApplePay");
        System.out.println(request.getAmount() + " TL paid by apple pay.");
        System.out.println("apple pay account: " + request.getApplePayEmail());
        System.out.println("Payment completed successfully.");
    }

    @Override
    public PaymentType getPaymentType() {
        return PaymentType.APPLEPAY;
    }


}
