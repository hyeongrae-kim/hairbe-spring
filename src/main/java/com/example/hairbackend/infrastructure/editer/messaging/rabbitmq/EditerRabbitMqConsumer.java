package com.example.hairbackend.infrastructure.editer.messaging.rabbitmq;

import com.example.hairbackend.config.RabbitMqName;
import com.example.hairbackend.domain.notification.NotificationService;
import com.rabbitmq.client.Channel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;


@Slf4j
@Component
@RequiredArgsConstructor
public class EditerRabbitMqConsumer {
    private final NotificationService notificationService;

    @RabbitHandler
    @RabbitListener(queues = RabbitMqName.QUEUE_EDITER_RESPONSE)
    public void receive(LinkedHashMap message) {
        validateMessage(message);
        Map<String,String> msgData = new HashMap<>();
        msgData.put("url", "123");
        msgData.put("urlzz", "11122");

//        System.out.println("EditerRabbitMqConsumer MSG: "+ message);
        notificationService.sendByTokenWithDataMessage(message.get("token").toString(),"헤어합성타이틀","내용",msgData);
        System.out.println("EditerRabbitMqConsumer MSG: "+ message);
    }

    private void validateMessage(LinkedHashMap message) {
        if (message.isEmpty()) {
            log.warn("RabbitMq - Editer 메시지가 존재하지 않습니다");
            throw new IllegalArgumentException("message cannot be empty");
        }
    }
}