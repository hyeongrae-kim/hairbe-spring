package com.example.hairbackend.infrastructure.editer.messaging;

import com.example.hairbackend.infrastructure.editer.messaging.rabbitmq.EditerRabbitMqProducer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EditerRabbitMqProducerTest {

    @Autowired
    EditerRabbitMqProducer producer;

    @Test
    public void test() throws Exception {
        for (int i=0;i<5;i++){
            Message message = new Message("messageId", "","",Integer.toString(i), "");
            producer.send(message);
        }
    }

}