package com.egin;

import com.egin.model.requests.CreditCardPaymentRequest;
import com.egin.model.requests.PaymentRequest;
import com.egin.resolver.PaymentStrategyResolver;
import com.egin.service.PaymentService;
import com.egin.service.impl.PaymentServiceImpl;
import com.egin.strategy.CreditCardPaymentStrategy;
import com.egin.strategy.PaymentStrategy;

import java.util.List;

public class Main {


    public static void main(String[] args) {

        final List<PaymentStrategy<?>> paymentStrategies = List
                .of(new CreditCardPaymentStrategy());

        final PaymentStrategyResolver paymentStrategyResolver = new PaymentStrategyResolver(paymentStrategies);

        PaymentService paymentService = new PaymentServiceImpl(paymentStrategyResolver);

        PaymentRequest paymentRequest = new CreditCardPaymentRequest(
                150,
                "123123123123",
                "12/25",
                "111",
                "Ahmet Egin"
        );

        paymentService.processPayment(paymentRequest);
    }


}