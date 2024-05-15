package com.example.hairbackend.infrastructure.messaging.rabbitmq;

import com.example.hairbackend.config.RabbitMqName;
import com.example.hairbackend.infrastructure.messaging.Message;
import com.example.hairbackend.infrastructure.messaging.MqMessage;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.retry.support.RetrySynchronizationManager;
import org.springframework.stereotype.Component;

@Slf4j
@Component
//@RequiredArgsConstructor
public class EditorRabbitMqProducer {
    private final RabbitTemplate defaultRabbitTemplate;
    private final RabbitTemplate updateRabbitTemplate;

    public EditorRabbitMqProducer(@Qualifier("defaultRabbitTemplate") RabbitTemplate defaultRabbitTemplate,
                           @Qualifier("updateRabbitTemplate") RabbitTemplate updateRabbitTemplate) {
        this.defaultRabbitTemplate = defaultRabbitTemplate;
        this.updateRabbitTemplate = updateRabbitTemplate;
    }
//    private ObjectMapper objectMapper;

    @Retryable(value = Exception.class, maxAttempts = 3)
    public <T> void sendDefaultMq(Message<T> message) {
//        try{
//            String messageJson = objectMapper.writeValueAsString(message);
//            System.out.println(messageJson);
//        } catch(JsonProcessingException e){
//            log.warn("RabbitMq - ediotr 메시지 로깅 실패", message, e);
//        }
        try {
            defaultRabbitTemplate.convertAndSend(
                    RabbitMqName.QUEUE_EDITOR_REQUEST,
                    message
            );
        } catch (AmqpException e) {
            log.warn("RabbitMq - editor 메시지 전송 실패 : {}>", message, e);
            throw e;
        }
    }

    @Retryable(value = Exception.class, maxAttempts = 3)
    public <T> void sendUpdateMq(MqMessage<T> message) {
        log.info(message.toString());
        try {
            updateRabbitTemplate.convertAndSend(
                    RabbitMqName.QUEUE_EDITOR_REQUEST,
                    message
            );
        } catch (AmqpException e) {
            log.warn("RabbitMq - editor 메시지 전송 실패 : {}>", message, e);
            throw e;
        }
    }

    public Long getDefaultMqQueueSize(){
        return defaultRabbitTemplate.execute(channel -> {
            channel.queueDeclarePassive(RabbitMqName.QUEUE_EDITOR_REQUEST);
            return channel.messageCount(RabbitMqName.QUEUE_EDITOR_REQUEST);
        });
    }

    public Long getUpdateMqQueueSize(){
        return updateRabbitTemplate.execute(channel -> {
            channel.queueDeclarePassive(RabbitMqName.QUEUE_EDITOR_REQUEST);
            return channel.messageCount(RabbitMqName.QUEUE_EDITOR_REQUEST);
        });
    }

    @Recover
    private <T> void onError(RuntimeException exception, Message<T> message) {
        int retryCount = RetrySynchronizationManager.getContext().getRetryCount();
        log.error("RabbitMq 메시지 재전송 실패 : {} >>> 재시도 횟수 : {}>", message, retryCount, exception);
        throw exception;
    }
}
