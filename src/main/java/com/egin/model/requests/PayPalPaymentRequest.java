package com.egin.model.requests;

import com.egin.model.enums.PaymentType;

public class PayPalPaymentRequest extends PaymentRequest{

    private String paypalEmail;

    public PayPalPaymentRequest(double amount, String paypalEmail) {
        super.setAmount(amount);
        this.paypalEmail = paypalEmail;
        super.setPaymentType(PaymentType.PAYPAL);
    }

    public String getPaypalEmail() {
        return paypalEmail;
    }

    public void setPaypalEmail(String paypalEmail) {
        this.paypalEmail = paypalEmail;
    }

}
