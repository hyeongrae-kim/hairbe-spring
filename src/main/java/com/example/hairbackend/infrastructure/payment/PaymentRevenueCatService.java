package com.example.hairbackend.infrastructure.payment;

import com.example.hairbackend.domain.payment.entity.PaymentRecord;
import com.example.hairbackend.domain.payment.service.PaymentService;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.service.UserService;
import com.example.hairbackend.infrastructure.payment.repository.PaymentRecordRepositoryAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;

@Service
@Transactional
@EnableAsync
@RequiredArgsConstructor
public class PaymentRevenueCatService implements PaymentService {
    final private UserService userService;
    final private PaymentRecordRepositoryAdapter paymentRecordRepositoryAdapter;

    @Async
    @Override
    public void receiveEvent(LinkedHashMap<String, Object> event) {
        String type = (String) event.get("type");
        String productId = (String) event.get("product_id");
        String eventId = (String) event.get("id");
        LinkedHashMap<String, Object> attr = (LinkedHashMap<String, Object>) event.get("subscriber_attributes");
        LinkedHashMap<String, Object> userAttr = (LinkedHashMap<String, Object>) attr.get("$user_name");
        String userName = (String) userAttr.get("value");

        boolean duplicated = paymentRecordRepositoryAdapter.existsByEventId(eventId);
        if(duplicated) return;

        User user = userService.getUserByName(userName);
        PaymentRecord paymentRecord = PaymentRecord.builder()
                .type(type)
                .productId(productId)
                .eventId(eventId)
                .user(user).build();
        paymentRecordRepositoryAdapter.save(paymentRecord);
    }
}
