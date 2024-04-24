package com.example.hairbackend.config;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.listener.api.RabbitListenerErrorHandler;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.annotation.EnableRetry;

@EnableRetry
@Configuration
@Slf4j
public class RabbitmqConfig {

    @Value("${spring.rabbitmq.host}")
    private String host;

    @Value("${spring.rabbitmq.username}")
    private String username;

    @Value("${spring.rabbitmq.password}")
    private String password;

    @Value("${spring.rabbitmq.port}")
    private int port;

    @Bean
    public Queue editReqQueue() {
        return new Queue(RabbitMqName.QUEUE_EDITOR_REQUEST, true);
    }

    @Bean
    public Queue editResQueue() {
        return new Queue(RabbitMqName.QUEUE_EDITOR_RESPONSE, true);
    }

    @Bean
    public TopicExchange editExchange() {
        return new TopicExchange(RabbitMqName.EXCHANGE_EDITOR);
    }

    @Bean
    public Binding bindingRequestQueueToExchange(TopicExchange exchange) {
        return BindingBuilder.bind(editReqQueue()).to(exchange).with("request.*");
    }

    @Bean
    public Binding bindingResponseQueueToExchange(TopicExchange topicExchange) {
        return BindingBuilder.bind(editResQueue()).to(topicExchange).with("response.*");
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, MessageConverter messageConverter) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter);
        return rabbitTemplate;
    }

    @Bean
    public MessageConverter messageConverter() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        return new Jackson2JsonMessageConverter(objectMapper);
    }

    @Bean
    public RabbitListenerErrorHandler errorHandler() {
        return (amqpMessage, message, exception) -> {
            log.error("Error handling message: " + message + " with error: " + exception.getMessage());
            return null;
        };
    }

}
