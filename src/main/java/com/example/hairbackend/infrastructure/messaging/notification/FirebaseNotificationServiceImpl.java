package com.example.hairbackend.infrastructure.messaging.notification;

import com.example.hairbackend.domain.common.exception.FirbaseMessageSendException;
import com.example.hairbackend.domain.common.exception.NotFoundFcmTokenException;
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

    private static final int MAX_RETRIES = 1;

    @Override
    @Async
    public void sendByTokenList(List<String> tokenList, String title, String body) {
        log.info("sendByTokenList executed on thread: {}", Thread.currentThread().getName());

        if (tokenList.isEmpty()) {
            throw new NotFoundFcmTokenException("토큰이 존재하지 않습니다.");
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
            throw new FirbaseMessageSendException("메세지 전송 오류가 발생했습니다." + e.getMessage());
        } finally {
            stopWatch.stop();
        }
    }

    @Override
    @Async
    public void sendNotificationWithDataMessage(String token, String topic, String title, String body, Map<String,String> data) {
        Notification notification = Notification.builder()
                .setTitle(title)
                .setBody(body)
                .build();

        Message.Builder messageBuilder = Message.builder()
                .setToken(token)
                .setTopic(topic)
                .putData("time", String.valueOf(LocalDateTime.now()));

        Message.Builder notificationMessageBuilder = Message.builder()
                .setToken(token)
                .setTopic(topic)
                .setNotification(notification)
                .putData("time", String.valueOf(LocalDateTime.now()));

        for (Map.Entry<String, String> entry : data.entrySet()) {
            messageBuilder.putData(entry.getKey(), entry.getValue());
            notificationMessageBuilder.putData(entry.getKey(), entry.getValue());
        }

        Message message = messageBuilder.build();
        Message notificationMessage = notificationMessageBuilder.build();
        for (int i = 0; i <= MAX_RETRIES; i++) {
            try {
                firebaseMessaging.send(message);
                firebaseMessaging.send(notificationMessage);
                break;
            } catch (FirebaseMessagingException e) {
                if (i==1){
                    throw new FirbaseMessageSendException("메세지 전송 오류가 발생했습니다." + e.getMessage());
                }
            }
        }
    }

    @Override
    @Async
    public void sendNotificationByToken(String token, String title, String body) {
        if (token.isEmpty()) {
            throw new NotFoundFcmTokenException("토큰이 존재하지 않습니다.");
        }
        Notification notification = Notification.builder()
                .setTitle(title)
                .setBody(body)
                .build();

        Message message = Message.builder()
                .setToken(token)
                .setNotification(notification)
                .build();

        try {
            firebaseMessaging.send(message);
        } catch (FirebaseMessagingException e) {
            throw new FirbaseMessageSendException("메세지 전송 오류가 발생했습니다." + e.getMessage());
        }
    }

    @Async
    public void sendMessageByToken(String token,String topic, String title, String body, Map<String,String> data) {
        if (token.isEmpty()) {
            throw new NotFoundFcmTokenException("토큰이 존재하지 않습니다.");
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
            throw new FirbaseMessageSendException("메세지 전송 오류가 발생했습니다." + e.getMessage());
        }
    }
}