package com.example.hairbackend.presentation.notification;

import com.example.hairbackend.domain.notification.NotificationService;
import com.example.hairbackend.domain.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/notification")
public class NotificationController {
    private final NotificationService notificationService;
    private final UserService userService;

    @PostMapping("/sendBulkMessage")
    public void sendBulkMessage(@RequestBody NotificationPayloadRequest payload) {
        List<String> tokenList = userService.getTokenList();
        String title = payload.getTitle();
        String body = payload.getBody();

        notificationService.sendByTokenList(tokenList, title, body);
    }

    @PostMapping("/sendBulkAdMessage")
    public void sendBulkAdMessage(@RequestBody NotificationPayloadRequest payload) {
        List<String> tokenList = userService.getTokenListByAdvertisementConsent();
        String title = payload.getTitle();
        String body = payload.getBody();

        notificationService.sendByTokenList(tokenList, title, body);
    }
}
