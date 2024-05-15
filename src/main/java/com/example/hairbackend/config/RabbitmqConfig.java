package com.example.hairbackend.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.listener.api.RabbitListenerErrorHandler;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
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

    @Value("${spring.rabbitmq.vhost.default}")
    private String defaultVirtualHost;

    @Value("${spring.rabbitmq.vhost.update}")
    private String updateVirtualHost;

    @Primary
    @Bean(name = "defaultConnectionFactory")
    public CachingConnectionFactory defaultConnectionFactory() {
        CachingConnectionFactory connectionFactory = new CachingConnectionFactory();
        connectionFactory.setHost(host);
        connectionFactory.setPort(port);
        connectionFactory.setUsername(username);
        connectionFactory.setPassword(password);
        connectionFactory.setVirtualHost(defaultVirtualHost);
        return connectionFactory;
    }

//    @Bean(name = "updateConnectionFactory")
//    public CachingConnectionFactory updateConnectionFactory() {
//        CachingConnectionFactory connectionFactory = new CachingConnectionFactory();
//        connectionFactory.setHost(host);
//        connectionFactory.setPort(port);
//        connectionFactory.setUsername(username);
//        connectionFactory.setPassword(password);
//        connectionFactory.setVirtualHost(updateVirtualHost);
//        return connectionFactory;
//    }

    @Primary
    @Bean(name = "defaultRabbitTemplate")
    public RabbitTemplate defaultRabbitTemplate(@Qualifier("defaultConnectionFactory") CachingConnectionFactory defaultConnectionFactory) {
        return new RabbitTemplate(defaultConnectionFactory);
    }

//    @Bean(name = "updateRabbitTemplate")
//    public RabbitTemplate updateRabbitTemplate(@Qualifier("updateConnectionFactory") CachingConnectionFactory updateConnectionFactory) {
//        return new RabbitTemplate(updateConnectionFactory);
//    }

    @Primary
    @Bean(name = "defaultRabbitListenerContainerFactory")
    public SimpleRabbitListenerContainerFactory defaultRabbitListenerContainerFactory(@Qualifier("defaultConnectionFactory") CachingConnectionFactory defaultConnectionFactory) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(defaultConnectionFactory);
        return factory;
    }

//    @Bean(name = "updateRabbitListenerContainerFactory")
//    public SimpleRabbitListenerContainerFactory updateRabbitListenerContainerFactory(@Qualifier("updateConnectionFactory") CachingConnectionFactory updateConnectionFactory) {
//        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
//        factory.setConnectionFactory(updateConnectionFactory);
//        return factory;
//    }

    // Default vhost configuration
    @Bean(name = "defaultEditorRequestQueue")
    public Queue defaultEditorRequestQueue() {
        return new Queue(RabbitMqName.QUEUE_EDITOR_REQUEST, true);
    }

    @Bean(name = "defaultEditorResponseQueue")
    public Queue defaultEditorResponseQueue() {
        return new Queue(RabbitMqName.QUEUE_EDITOR_RESPONSE, true);
    }

    @Bean(name = "defaultEditorExchange")
    public TopicExchange defaultEditorExchange() {
        return new TopicExchange("EDITOR_EXCHANGE");
    }

    @Bean
    public Binding bindingDefaultRequestQueueToExchange(@Qualifier("defaultEditorRequestQueue") Queue queue,
                                                        @Qualifier("defaultEditorExchange") TopicExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with("request.*");
    }

    @Bean
    public Binding bindingDefaultResponseQueueToExchange(@Qualifier("defaultEditorResponseQueue") Queue queue,
                                                         @Qualifier("defaultEditorExchange") TopicExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with("response.*");
    }

    // Update vhost configuration
//    @Bean(name = "updateEditorRequestQueue")
//    public Queue updateEditorRequestQueue() {
//        return new Queue(RabbitMqName.QUEUE_EDITOR_REQUEST, true);
//    }
//
//    @Bean(name = "updateEditorResponseQueue")
//    public Queue updateEditorResponseQueue() {
//        return new Queue(RabbitMqName.QUEUE_EDITOR_RESPONSE, true);
//    }
//
//    @Bean(name = "updateEditorExchange")
//    public TopicExchange updateEditorExchange() {
//        return new TopicExchange("EDITOR_EXCHANGE");
//    }
//
//    @Bean
//    public Binding bindingUpdateRequestQueueToExchange(@Qualifier("updateEditorRequestQueue") Queue queue,
//                                                       @Qualifier("updateEditorExchange") TopicExchange exchange) {
//        return BindingBuilder.bind(queue).to(exchange).with("request.*");
//    }
//
//    @Bean
//    public Binding bindingUpdateResponseQueueToExchange(@Qualifier("updateEditorResponseQueue") Queue queue,
//                                                        @Qualifier("updateEditorExchange") TopicExchange exchange) {
//        return BindingBuilder.bind(queue).to(exchange).with("response.*");
//    }

//    @Bean
//    public Queue editReqQueue() {
//        return new Queue(RabbitMqName.QUEUE_EDITOR_REQUEST, true);
//    }
//
//    @Bean
//    public Queue editResQueue() {
//        return new Queue(RabbitMqName.QUEUE_EDITOR_RESPONSE, true);
//    }

//    @Bean
//    public TopicExchange editExchange() {
//        return new TopicExchange(RabbitMqName.EXCHANGE_EDITOR);
//    }

//    @Bean
//    public Binding bindingRequestQueueToExchange(TopicExchange exchange) {
//        return BindingBuilder.bind(editReqQueue()).to(exchange).with("request.*");
//    }
//
//    @Bean
//    public Binding bindingResponseQueueToExchange(TopicExchange topicExchange) {
//        return BindingBuilder.bind(editResQueue()).to(topicExchange).with("response.*");
//    }

//    @Bean
//    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, MessageConverter messageConverter) {
//        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
//        rabbitTemplate.setMessageConverter(messageConverter);
//        return rabbitTemplate;
//    }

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
