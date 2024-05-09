package com.example.hairbackend.infrastructure.payment.repository;

import com.example.hairbackend.domain.payment.entity.PaymentRecord;
import com.example.hairbackend.domain.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentRecordRepositoryAdapter implements PaymentRepository {
    private final JpaPaymentRecordRepository jpaPaymentRecordRepository;
    @Override
    public boolean existsByEventId(String eventId) {
        return jpaPaymentRecordRepository.existsByEventId(eventId);
    }

    @Override
    public PaymentRecord save(PaymentRecord paymentRecord) {
        return jpaPaymentRecordRepository.save(paymentRecord);
    }
}
