package com.example.hairbackend.domain.notification.service;

import java.util.List;

public interface NotificationService {
    void sendByTokenList(List<String> tokenList, String title, String body);
}
