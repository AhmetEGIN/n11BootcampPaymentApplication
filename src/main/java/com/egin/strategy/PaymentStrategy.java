package com.egin.strategy;

import com.egin.model.enums.PaymentType;
import com.egin.model.requests.PaymentRequest;

public interface PaymentStrategy <T extends PaymentRequest> {

    void pay(T request);

    PaymentType getPaymentType();

}
