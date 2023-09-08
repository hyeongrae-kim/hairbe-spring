package com.example.hairbackend.infrastructure.editer.messaging.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Slf4j
@Component
@RequiredArgsConstructor
public class EditerKafkaProducer {
//    private final KafkaTemplate<String, String> kafkaTemplate;
//
//    public void sendBid(String topic, String uuid) {
//        log.info("sendKafka");
//        this.kafkaTemplate.send(topic, uuid);
//    }
}
