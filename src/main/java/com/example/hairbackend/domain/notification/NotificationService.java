package com.example.hairbackend.domain.notification;

import java.util.List;
import java.util.Map;

public interface NotificationService {
    void sendByTokenList(List<String> tokenList, String title, String body);
    void sendByTokenWithDataMessage(String token, String topic, String title, String body, Map<String,String> object);
    void sendByToken(String token, String topic, String title, String body);
    void sendMessageByToken(String token, String topic, String title, String body, Map<String,String> object);
}
