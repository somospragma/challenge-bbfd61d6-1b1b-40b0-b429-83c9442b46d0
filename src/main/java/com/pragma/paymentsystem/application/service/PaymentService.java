package com.pragma.paymentsystem.application.service;

import com.pragma.paymentsystem.domain.model.PaymentEvent;
import com.pragma.paymentsystem.domain.service.PaymentEventHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class PaymentService {
    private final PaymentEventHandler paymentEventHandler;
    private final ExecutorService executorService = Executors.newFixedThreadPool(10);

    @Autowired
    public PaymentService(PaymentEventHandler paymentEventHandler) {
        this.paymentEventHandler = paymentEventHandler;
    }

    public void processPaymentEvent(PaymentEvent event) {
        executorService.submit(() -> paymentEventHandler.handlePaymentEvent(event));
    }
}