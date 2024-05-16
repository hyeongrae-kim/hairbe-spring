package com.example.hairbackend.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.listener.api.RabbitListenerErrorHandler;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.amqp.SimpleRabbitListenerContainerFactoryConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.retry.annotation.EnableRetry;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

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

    @Bean()
    @Primary
    @Qualifier("defaultConnectionFactory")
    public ConnectionFactory defaultConnectionFactory() {
        try{
            CachingConnectionFactory connectionFactory = new CachingConnectionFactory();
            connectionFactory.setHost(host);
            connectionFactory.setPort(port);
            connectionFactory.setUsername(username);
            connectionFactory.setPassword(password);
            connectionFactory.setVirtualHost(defaultVirtualHost);
            connectionFactory.getRabbitConnectionFactory().useSslProtocol("TLSv1.2");
            return connectionFactory;
        } catch(NoSuchAlgorithmException | KeyManagementException e){
            throw new RuntimeException("Connection Factory 초기화에 실패하였습니다.: " + e.getMessage());
        }
    }

    @Bean()
    @Qualifier("updateConnectionFactory")
    public ConnectionFactory updateConnectionFactory() {
        try{
            CachingConnectionFactory connectionFactory = new CachingConnectionFactory();
            connectionFactory.setHost(host);
            connectionFactory.setPort(port);
            connectionFactory.setUsername(username);
            connectionFactory.setPassword(password);
            connectionFactory.setVirtualHost(updateVirtualHost);
            connectionFactory.getRabbitConnectionFactory().useSslProtocol("TLSv1.2");
            return connectionFactory;
        } catch(NoSuchAlgorithmException | KeyManagementException e){
            throw new RuntimeException("Connection Factory 초기화에 실패하였습니다.: " + e.getMessage());
        }
    }

    @Bean()
    @Qualifier("defaultRabbitTemplate")
    public RabbitTemplate defaultRabbitTemplate(@Qualifier("defaultConnectionFactory") ConnectionFactory defaultConnectionFactory, MessageConverter messageConverter) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(defaultConnectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter);
        return rabbitTemplate;
    }

    @Bean()
    @Qualifier("updateRabbitTemplate")
    public RabbitTemplate updateRabbitTemplate(@Qualifier("updateConnectionFactory") ConnectionFactory updateConnectionFactory, MessageConverter messageConverter) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(updateConnectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter);
        return rabbitTemplate;
    }

    @Bean()
    @Qualifier("defaultRabbitListenerContainerFactory")
    public SimpleRabbitListenerContainerFactory defaultRabbitListenerContainerFactory(@Qualifier("defaultConnectionFactory") ConnectionFactory defaultConnectionFactory, SimpleRabbitListenerContainerFactoryConfigurer configurer) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        configurer.configure(factory, defaultConnectionFactory);
        factory.setMessageConverter(messageConverter());
        return factory;
    }

    @Bean()
    @Qualifier("updateRabbitListenerContainerFactory")
    public SimpleRabbitListenerContainerFactory updateRabbitListenerContainerFactory(@Qualifier("updateConnectionFactory") ConnectionFactory updateConnectionFactory, SimpleRabbitListenerContainerFactoryConfigurer configurer) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        configurer.configure(factory, updateConnectionFactory);
        factory.setMessageConverter(messageConverter());
        return factory;
    }

    // Default vhost configuration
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


    // Update vhost configuration
    @Bean(name = "updateEditorRequestQueue")
    public Queue updateEditorRequestQueue() {
        return new Queue(RabbitMqName.QUEUE_EDITOR_REQUEST, true);
    }

    @Bean(name = "updateEditorResponseQueue")
    public Queue updateEditorResponseQueue() {
        return new Queue(RabbitMqName.QUEUE_EDITOR_RESPONSE, true);
    }

    @Bean
    public Binding bindingUpdateRequestQueueToExchange(@Qualifier("updateEditorRequestQueue") Queue queue) {
        return BindingBuilder.bind(queue).to(new DirectExchange("")).with(RabbitMqName.QUEUE_EDITOR_REQUEST);
    }

    @Bean
    public Binding bindingUpdateResponseQueueToExchange(@Qualifier("updateEditorResponseQueue") Queue queue) {
        return BindingBuilder.bind(queue).to(new DirectExchange("")).with(RabbitMqName.QUEUE_EDITOR_RESPONSE);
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
