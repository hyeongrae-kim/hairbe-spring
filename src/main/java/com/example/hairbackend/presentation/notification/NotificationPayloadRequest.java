package com.example.hairbackend.presentation.notification;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class NotificationPayloadRequest {
    private String title;
    private String body;
}
