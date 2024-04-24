package com.example.hairbackend.infrastructure.messaging.rabbitmq;

import com.example.hairbackend.application.editor.EditorRequestService;
import com.example.hairbackend.config.RabbitMqName;
import com.example.hairbackend.domain.common.service.FileServerService;
import com.example.hairbackend.domain.editor.*;
import com.example.hairbackend.domain.notification.NotificationService;
import com.example.hairbackend.domain.user.entity.Language;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.service.UserService;
import com.example.hairbackend.infrastructure.messaging.notification.NotificationMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;


@Slf4j
@Component
@RequiredArgsConstructor
public class EditorRabbitMqConsumer {
    private final NotificationService notificationService;
    private final UserService userService;
    private final EditorRequestService editorRequestService;
    private final FileServerService fileServerService;

    @Value("${cloud.aws.s3.sticker.bucket}")
    private String editor_bucket;

    @RabbitHandler
    @RabbitListener(queues = RabbitMqName.QUEUE_EDITOR_RESPONSE)
    public void receive(MqRespMessage mqRespMessage) {
        log.info(mqRespMessage.toString());
        if (mqRespMessage.getImage_name() == null) {
            log.warn("RabbitMq - editor 메시지가 존재하지 않습니다");
            throw new IllegalArgumentException("message cannot be empty");
        }

        String token = mqRespMessage.getToken();
        String imageName = mqRespMessage.getImage_name();

        User user = userService.getToken(token);
        Language language = user.getLanguage();

        EditorRequest editorRequest = editorRequestService.updateCompleteByMqRespMsg(mqRespMessage);

        Map<String, String> msgData = new HashMap<>();
        if(editorRequest.getComplete()){
            msgData.put("type", "editor");
            msgData.put("status", "success");
            msgData.put("imgName", imageName);
        } else{
            msgData.put("type", "editor");
            msgData.put("status", "false");
            msgData.put("imgName", imageName);
        }

        String title = NotificationMessage.EDIT_COMPLETE_TITLE;
        String content = NotificationMessage.EDIT_COMPLETE_CONTENT;
        if (language.equals(Language.EN)) {
            title = NotificationMessage.EDIT_COMPLETE_TITLE_EN;
            content = NotificationMessage.EDIT_COMPLETE_CONTENT_EN;
        }

        notificationService.sendNotificationWithDataMessage(token, "", title, content, msgData);
    }

    private void validateMessage(LinkedHashMap message) {
        if (message.isEmpty()) {
            log.warn("RabbitMq - editor 메시지가 존재하지 않습니다");
            throw new IllegalArgumentException("message cannot be empty");
        }
    }
}