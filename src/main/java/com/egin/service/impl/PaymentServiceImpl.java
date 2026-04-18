package com.egin.service.impl;

import com.egin.model.requests.PaymentRequest;
import com.egin.resolver.PaymentStrategyResolver;
import com.egin.service.PaymentService;
import com.egin.strategy.PaymentStrategy;

public class PaymentServiceImpl implements PaymentService {

    private final PaymentStrategyResolver paymentStrategyResolver;

    public PaymentServiceImpl(final PaymentStrategyResolver paymentStrategyResolver) {
        this.paymentStrategyResolver = paymentStrategyResolver;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends PaymentRequest> void processPayment(T request) {
        PaymentStrategy<T> paymentStrategy = (PaymentStrategy<T>) paymentStrategyResolver
                .resolve(request.getPaymentType());

        paymentStrategy.pay(request);
    }


}
