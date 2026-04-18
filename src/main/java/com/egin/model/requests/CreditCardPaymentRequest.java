package com.egin.model.requests;

import com.egin.model.enums.PaymentType;

public class CreditCardPaymentRequest extends PaymentRequest {

    private String cardNumber;
    private String expiryDate;
    private String cvv;
    private String cardHolderName;

    public CreditCardPaymentRequest(double amount, String cardNumber, String expiryDate, String cvv, String cardHolderName) {
        super.setAmount(amount);
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
        this.cardHolderName = cardHolderName;
        super.setPaymentType(PaymentType.CREDIT_CARD);
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getExpiryMonth() {
        return expiryDate;
    }

    public void setExpiryMonth(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getExpiryYear() {
        return cvv;
    }

    public void setExpiryYear(String cvv) {
        this.cvv = cvv;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }

    public void setCardHolderName(String cardHolderName) {
        this.cardHolderName = cardHolderName;
    }
}
