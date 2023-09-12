package com.example.hairbackend.infrastructure.editor.messaging.rabbitmq;

import com.example.hairbackend.config.RabbitMqName;
import com.example.hairbackend.domain.notification.NotificationService;
import com.example.hairbackend.infrastructure.notification.service.NotificationMessage;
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

    @RabbitHandler
    @RabbitListener(queues = RabbitMqName.QUEUE_EDITOR_RESPONSE)
    public void receive(LinkedHashMap message) {
        System.out.println("editorRabbitMqConsumer MSG: "+ message);
        validateMessage(message);
        Map<String,String> msgData = new HashMap<>();
        msgData.put("img_url", message.get("img_url").toString());
        notificationService.sendByTokenWithDataMessage(message.get("token").toString(), "TOPIC_EDIT_COMPLETE", NotificationMessage.EDIT_COMPLETE_TITLE, NotificationMessage.EDIT_COMPLETE_CONTENT,msgData);
    }

    private void validateMessage(LinkedHashMap message) {
        if (message.isEmpty()) {
            log.warn("RabbitMq - editor 메시지가 존재하지 않습니다");
            throw new IllegalArgumentException("message cannot be empty");
        }
    }
}