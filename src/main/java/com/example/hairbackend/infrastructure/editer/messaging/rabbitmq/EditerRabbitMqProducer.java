package com.example.hairbackend.infrastructure.editer.messaging.rabbitmq;

import com.example.hairbackend.config.RabbitMqName;
import com.example.hairbackend.infrastructure.editer.messaging.Message;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.retry.support.RetrySynchronizationManager;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class EditerRabbitMqProducer {
    private final RabbitTemplate rabbitTemplate;

    @Retryable(value = Exception.class, maxAttempts = 3)
    public <T> void send(Message<T> message) {
        try {
            rabbitTemplate.convertAndSend(
                    RabbitMqName.QUEUE_EDITER_REQUEST,
                    message
            );
        } catch (AmqpException e) {
            log.warn("RabbitMq - Editer 메시지 전송 실패 : {}>", message, e);
            throw e;
        }
    }

    public Long getQueueSize(){
        return rabbitTemplate.execute(channel -> {
            channel.queueDeclarePassive(RabbitMqName.QUEUE_EDITER_REQUEST);
            return channel.messageCount(RabbitMqName.QUEUE_EDITER_REQUEST);
        });
    }

    @Recover
    private <T> void onError(RuntimeException exception, Message<T> message) {
        int retryCount = RetrySynchronizationManager.getContext().getRetryCount();
        log.error("RabbitMq 메시지 재전송 실패 : {} >>> 재시도 횟수 : {}>", message, retryCount, exception);
        throw exception;
    }
}
