package com.example.hairbackend.domain.payment.service;

import java.util.LinkedHashMap;

public interface PaymentService {
    void receiveEvent(LinkedHashMap<String, Object> event);
}
