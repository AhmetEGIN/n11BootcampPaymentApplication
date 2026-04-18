package com.egin.service;

import com.egin.model.requests.PaymentRequest;

public interface PaymentService {

    <T extends PaymentRequest> void processPayment(T request);

}
