package com.example.hairbackend.infrastructure.payment.repository;

import com.example.hairbackend.domain.payment.entity.PaymentRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaPaymentRecordRepository extends JpaRepository<PaymentRecord, Long> {
    boolean existsByEventId(String eventId);
}
