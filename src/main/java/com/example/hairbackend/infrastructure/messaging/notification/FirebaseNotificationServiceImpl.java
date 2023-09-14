package com.example.hairbackend.infrastructure.messaging.notification;

import com.example.hairbackend.domain.notification.NotificationService;
import com.google.firebase.messaging.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.StopWatch;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class FirebaseNotificationServiceImpl implements NotificationService {
    private final FirebaseMessaging firebaseMessaging;

    @Override
    @Async
    public void sendByTokenList(List<String> tokenList, String title, String body) {
        log.info("sendByTokenList executed on thread: {}", Thread.currentThread().getName());

        if (tokenList.isEmpty()) {
            throw new IllegalArgumentException("토큰이 존재하지 않습니다.");
        }
        Notification notification = Notification.builder()
                .setTitle(title)
                .setBody(body)
                .build();

        int batchSize = 500;
        int totalTokens = tokenList.size();
        int startIndex = 0;
        int endIndex = 0;

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();

        try {
            while (startIndex < totalTokens) {
                endIndex = Math.min(startIndex + batchSize, totalTokens);
                List<String> batchTokens = tokenList.subList(startIndex, endIndex);

                List<Message> messages = batchTokens.stream().map(token -> Message.builder()
                        .putData("time", String.valueOf(LocalDateTime.now()))
                        .setNotification(notification)
                        .setToken(token)
                        .build()).collect(Collectors.toList());

                firebaseMessaging.sendAll(messages);

                startIndex += batchSize;
            }

            // Log the execution time after all batches are sent
            log.info("sendByTokenList method took {} ms to execute.", stopWatch.getTotalTimeMillis());
        } catch (FirebaseMessagingException e) {
            throw new RuntimeException(e);
        } finally {
            stopWatch.stop();
        }
    }

    @Override
    @Async
    public void sendByTokenWithDataMessage(String token,String topic, String title, String body, Map<String,String> data) {
        if (token.isEmpty()) {
            throw new IllegalArgumentException("토큰이 존재하지 않습니다.");
        }
        Notification notification = Notification.builder()
                .setTitle(title)
                .setBody(body)
                .build();

        Message notification_message = Message.builder()
                .setToken(token)
                .setTopic(topic)
                .setNotification(notification)
                .build();

        Message.Builder messageBuilder = Message.builder()
                .setToken(token)
                .setTopic(topic)
                .putData("time", String.valueOf(LocalDateTime.now()));

        for (Map.Entry<String, String> entry : data.entrySet()) {
            messageBuilder.putData(entry.getKey(), entry.getValue());
        }

        Message message = messageBuilder.build();

        try {
            firebaseMessaging.send(message);
            firebaseMessaging.send(notification_message);
        } catch (FirebaseMessagingException e) {
            System.err.println("Error sending message: " + e.getMessage());
        }
    }

    @Override
    @Async
    public void sendByToken(String token,String topic, String title, String body) {
        if (token.isEmpty()) {
            throw new IllegalArgumentException("토큰이 존재하지 않습니다.");
        }
        Notification notification = Notification.builder()
                .setTitle(title)
                .setBody(body)
                .build();

        Message message = Message.builder()
                .setToken(token)
                .setTopic(topic)
                .setNotification(notification)
                .build();

        try {
            firebaseMessaging.send(message);
        } catch (FirebaseMessagingException e) {
            System.err.println("Error sending message: " + e.getMessage());
        }
    }

    @Async
    public void sendMessageByToken(String token,String topic, String title, String body, Map<String,String> data) {
        if (token.isEmpty()) {
            throw new IllegalArgumentException("토큰이 존재하지 않습니다.");
        }

        Message.Builder messageBuilder = Message.builder()
                .setToken(token)
                .setTopic(topic)
                .putData("time", String.valueOf(LocalDateTime.now()));

        for (Map.Entry<String, String> entry : data.entrySet()) {
            messageBuilder.putData(entry.getKey(), entry.getValue());
        }

        Message message = messageBuilder.build();

        try {
            firebaseMessaging.send(message);
        } catch (FirebaseMessagingException e) {
            System.err.println("Error sending message: " + e.getMessage());
        }
    }
}