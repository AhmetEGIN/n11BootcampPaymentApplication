package com.egin;

import com.egin.model.requests.ApplePayPaymentRequest;
import com.egin.model.requests.CreditCardPaymentRequest;
import com.egin.model.requests.PayPalPaymentRequest;
import com.egin.model.requests.PaymentRequest;
import com.egin.resolver.PaymentStrategyResolver;
import com.egin.service.PaymentService;
import com.egin.service.impl.PaymentServiceImpl;
import com.egin.strategy.ApplePayPaymentStrategy;
import com.egin.strategy.CreditCardPaymentStrategy;
import com.egin.strategy.PayPalPaymentStrategy;
import com.egin.strategy.PaymentStrategy;

import java.util.List;

public class Main {


    public static void main(String[] args) {

        final List<PaymentStrategy<?>> paymentStrategies = List
                .of(
                        new CreditCardPaymentStrategy(),
                        new ApplePayPaymentStrategy(),
                        new PayPalPaymentStrategy()
                );

        final PaymentStrategyResolver paymentStrategyResolver = new PaymentStrategyResolver(paymentStrategies);

        PaymentService paymentService = new PaymentServiceImpl(paymentStrategyResolver);

        PaymentRequest creditCardPaymentRequest = new CreditCardPaymentRequest(
                150,
                "123123123123",
                "12/25",
                "111",
                "Ahmet Egin"
        );

        PaymentRequest applePayPaymentRequest = new ApplePayPaymentRequest(
                200,
                "ahmetapple@gmail.com"
        );

        PaymentRequest payPalPaymentRequest = new PayPalPaymentRequest(
                300,
                "ahmet@gmail.com"
        );


        paymentService.processPayment(creditCardPaymentRequest);
        System.out.println("---------------------------");
        paymentService.processPayment(applePayPaymentRequest);
        System.out.println("---------------------------");
        paymentService.processPayment(payPalPaymentRequest);

    }


}