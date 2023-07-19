package com.example.hairbackend.infrastructure.notification.service;

import com.example.hairbackend.domain.notification.service.NotificationService;
import com.example.hairbackend.presentation.common.ApiResponse;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.messaging.*;
import com.google.firebase.messaging.Notification;
import com.google.rpc.context.AttributeContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class FirebaseNotificationServiceImpl implements NotificationService {

    // 알림 보내기
    @Override
    public void sendByTokenList(List<String> tokenList, String title, String body) {
        if (tokenList.isEmpty()){
            throw new IllegalArgumentException("Token list is empty");
        }
        List<Message> messages = tokenList.stream().map(token -> Message.builder()
                .putData("time", String.valueOf(LocalDateTime.now()))
                .setNotification(Notification.builder().setTitle(title).setBody(body).build())
                .setToken(token)
                .build()).collect(Collectors.toList());

        BatchResponse response;
        try {
            response = FirebaseMessaging.getInstance().sendAll(messages);

            if (response.getFailureCount() > 0) {
                List<SendResponse> responses = response.getResponses();
                List<String> failedTokens = new ArrayList<>();

                for (int i = 0; i < responses.size(); i++) {
                    if (!responses.get(i).isSuccessful()) {
                        failedTokens.add(tokenList.get(i));
                    }
                }
                log.error("List of tokens are not valid FCM token : " + failedTokens);
            }
        } catch (FirebaseMessagingException e) {
            log.error("cannot send to memberList push message. error info : {}", e.getMessage());
        }
    }
}