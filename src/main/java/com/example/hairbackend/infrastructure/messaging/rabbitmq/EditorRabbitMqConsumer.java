package com.example.hairbackend.infrastructure.messaging.rabbitmq;

import com.example.hairbackend.config.RabbitMqName;
import com.example.hairbackend.domain.notification.NotificationService;
import com.example.hairbackend.domain.user.entity.Language;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.service.UserService;
import com.example.hairbackend.infrastructure.messaging.notification.NotificationMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;


@Slf4j
@Component
@RequiredArgsConstructor
public class EditorRabbitMqConsumer {
    private final NotificationService notificationService;
    private final UserService userService;

    @RabbitHandler
    @RabbitListener(queues = RabbitMqName.QUEUE_EDITOR_RESPONSE)
    public void receive(LinkedHashMap message) {
        log.info(message.toString());
        validateMessage(message);
        Map<String,String> msgData = new HashMap<>();
        msgData.put("type", "editor");
        if (message.get("message_id") != null){
            msgData.put("key", (String) message.get("message_id"));
        }
        msgData.put("img_url", message.get("img_url").toString());
        String token = message.get("token").toString();

        String title = NotificationMessage.EDIT_COMPLETE_TITLE;
        String content = NotificationMessage.EDIT_COMPLETE_CONTENT;

        // app 버전 올리면 수정 (예전 api 대응 코드)
        if (message.get("language") == null){
            User user = userService.getToken(token);
            if (user.getLanguage() != null && user.getLanguage().equals(Language.EN)){
                title = NotificationMessage.EDIT_COMPLETE_TITLE_EN;
                content = NotificationMessage.EDIT_COMPLETE_CONTENT_EN;
            }
        }
        else {
            if (message.get("language").toString().equals(Language.EN)){
                title = NotificationMessage.EDIT_COMPLETE_TITLE_EN;
                content = NotificationMessage.EDIT_COMPLETE_CONTENT_EN;
            }
        }
        log.info(message.get("message_id").toString());
        log.info(message.get("message_id").toString());
        log.info(message.get("message_id").toString());
        log.info(message.get("message_id").toString());
        log.info(message.get("message_id").toString());
        log.info(message.get("message_id").toString());
        log.info(message.get("message_id").toString());
        log.info(message.get("message_id").toString());
        log.info(message.get("message_id").toString());
        log.info(message.get("message_id").toString());
        log.info(message.get("message_id").toString());

        if (message.get("message_id") != null && message.get("message_id").toString() == "Bald_msg"){
            log.info("bald~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            log.info(message.get("img_url").toString());
            notificationService.sendMessageByToken(token, "",msgData);
        }
        else {
            notificationService.sendNotificationWithDataMessage(token, "", title, content,msgData);
        }
    }

    private void validateMessage(LinkedHashMap message) {
        if (message.isEmpty()) {
            log.warn("RabbitMq - editor 메시지가 존재하지 않습니다");
            throw new IllegalArgumentException("message cannot be empty");
        }
    }
}