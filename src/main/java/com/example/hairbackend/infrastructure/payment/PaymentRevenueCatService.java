package com.example.hairbackend.infrastructure.payment;

import com.example.hairbackend.domain.payment.entity.PaymentRecord;
import com.example.hairbackend.domain.payment.service.PaymentService;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.service.UserService;
import com.example.hairbackend.infrastructure.payment.repository.PaymentRecordRepositoryAdapter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;

@Service
@Transactional
@Slf4j
@EnableAsync
@RequiredArgsConstructor
public class PaymentRevenueCatService implements PaymentService {
    final private UserService userService;
    final private PaymentRecordRepositoryAdapter paymentRecordRepositoryAdapter;

    @Async
    @Override
    public void receiveEvent(LinkedHashMap<String, Object> body) {
        try {
            LinkedHashMap<String, Object> event = safelyGetMap(body, "event");
            if(event==null){
                log.warn("Payment webhook send null event");
                return;
            }
            String type = safelyGetString(event, "type");
            String productId = safelyGetString(event, "product_id");
            String eventId = safelyGetString(event, "id");
            String paymentId = safelyGetString(event, "app_user_id");
            String userName = null;

            LinkedHashMap<String, Object> attr = safelyGetMap(event, "subscriber_attributes");
            if (attr != null) {
                LinkedHashMap<String, Object> userAttr = safelyGetMap(event, "user_name");
                userName = userAttr != null ? safelyGetString(userAttr, "value") : null;
            }

            boolean duplicated = paymentRecordRepositoryAdapter.existsByEventId(eventId);
            if (duplicated) return;

            PaymentRecord paymentRecord;
            if (userName == null) {
                paymentRecord = PaymentRecord.builder()
                        .type(type)
                        .productId(productId)
                        .eventId(eventId)
                        .paymentId(paymentId)
                        .build();
            } else{
                paymentRecord = PaymentRecord.builder()
                        .type(type)
                        .productId(productId)
                        .eventId(eventId)
                        .paymentId(paymentId)
                        .user(userService.getUserByName(userName)).build();
            }
            paymentRecordRepositoryAdapter.save(paymentRecord);
        } catch (RuntimeException e) {
            // Todo: Sentry logging
            log.warn("Fail to save payment event: " + e);
        }
    }

    private String safelyGetString(LinkedHashMap<String, Object> map, String key) {
        if (map.containsKey(key) && map.get(key) instanceof String) {
            return (String) map.get(key);
        }
        return null;
    }

    private LinkedHashMap<String, Object> safelyGetMap(LinkedHashMap<String, Object> map, String key) {
        if (map.containsKey(key) && map.get(key) instanceof LinkedHashMap) {
            return (LinkedHashMap<String, Object>) map.get(key);
        }
        return null;
    }
}
