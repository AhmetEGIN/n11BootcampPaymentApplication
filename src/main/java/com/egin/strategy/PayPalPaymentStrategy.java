package com.egin.strategy;

import com.egin.model.enums.PaymentType;
import com.egin.model.requests.PayPalPaymentRequest;

public class PayPalPaymentStrategy implements PaymentStrategy<PayPalPaymentRequest> {


    @Override
    public void pay(PayPalPaymentRequest request) {
        System.out.println("Payment started with PAYPAL");
        System.out.println(request.getAmount() + " TL paid by PayPal.");
        System.out.println("PayPal account: " + request.getPaypalEmail());
        System.out.println("Payment completed successfully.");
    }

    @Override
    public PaymentType getPaymentType() {
        return PaymentType.PAYPAL;
    }
}
