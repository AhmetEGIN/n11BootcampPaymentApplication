package com.egin.resolver;

import com.egin.model.enums.PaymentType;
import com.egin.strategy.PaymentStrategy;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class PaymentStrategyResolver {

    private final Map<PaymentType, PaymentStrategy<?>> strategyMap;

    public PaymentStrategyResolver(final List<PaymentStrategy<?>> strategies) {
        this.strategyMap = new EnumMap<>(PaymentType.class);

        strategies.stream()
                .forEach(strategy -> strategyMap.put(strategy.getPaymentType(), strategy));

    }

    public PaymentStrategy<?> resolve(final PaymentType paymentType) {
        final PaymentStrategy<?> strategy = strategyMap.get(paymentType);

        if (strategy == null) {
            throw new IllegalArgumentException("No strategy found for payment type: " + paymentType);
        }

        return strategy;
    }

}
