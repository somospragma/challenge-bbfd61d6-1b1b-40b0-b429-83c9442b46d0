package com.pragma.paymentsystem.domain.service;

import com.pragma.paymentsystem.domain.model.PaymentEvent;

public interface PaymentEventHandler {
    void handlePaymentEvent(PaymentEvent event);
}