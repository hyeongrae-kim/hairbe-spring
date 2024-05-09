package com.example.hairbackend.domain.payment.repository;

import com.example.hairbackend.domain.payment.entity.PaymentRecord;

public interface PaymentRepository {
    boolean existsByEventId(String eventId);
    PaymentRecord save(PaymentRecord paymentRecord);
}
