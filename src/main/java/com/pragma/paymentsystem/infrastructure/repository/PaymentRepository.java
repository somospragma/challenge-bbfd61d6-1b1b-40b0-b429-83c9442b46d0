package com.pragma.paymentsystem.infrastructure.repository;

import com.pragma.paymentsystem.domain.model.PaymentEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentEvent, Long> {}