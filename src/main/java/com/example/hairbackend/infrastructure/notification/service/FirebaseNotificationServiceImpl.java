package com.example.hairbackend.infrastructure.notification.service;

import com.example.hairbackend.domain.notification.service.NotificationService;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingException;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FirebaseNotificationServiceImpl implements NotificationService {
    private final FirebaseMessaging firebaseMessaging;

    @Override
    public void sendByTokenList(List<String> tokenList, String title, String body) {
        if (tokenList.isEmpty()){
            throw new IllegalArgumentException("Token list is empty");
        }
        Notification notification = Notification.builder()
                .setTitle(title)
                .setBody(body)
                .build();

        List<Message> messages = tokenList.stream().map(token -> Message.builder()
                .putData("time", String.valueOf(LocalDateTime.now()))
                .setNotification(notification)
                .setToken(token)
                .build()).collect(Collectors.toList());

        try {
            firebaseMessaging.sendAll(messages);

        } catch (FirebaseMessagingException e) {
            throw new RuntimeException(e);
        }
    }
}
