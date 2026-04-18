package com.egin.model.requests;

import com.egin.model.enums.PaymentType;

public class ApplePayPaymentRequest extends PaymentRequest {

    private String applePayEmail;

    public ApplePayPaymentRequest(double amount, String applePayEmail) {
        this.applePayEmail = applePayEmail;
        super.setAmount(amount);
        super.setPaymentType(PaymentType.APPLEPAY);
    }

    public String getApplePayEmail() {
        return applePayEmail;
    }

    public void setApplePayEmail(String applePayEmail) {
        this.applePayEmail = applePayEmail;
    }
}
