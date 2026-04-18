package com.egin.model.requests;

import com.egin.model.enums.PaymentType;

public abstract class PaymentRequest {

    private double amount;
    private PaymentType paymentType;


    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }
}
