package com.example.hairbackend.config;

public class RabbitMqName {
    private RabbitMqName() {
        throw new IllegalStateException("Constant class");
    }
    public static final String QUEUE_EDITOR_REQUEST = "EDITOR_REQUEST";
    public static final String QUEUE_EDITOR_RESPONSE = "EDITOR_RESPONSE";
    public static final String EXCHANGE_EDITOR = "TOPIC_EDITOR";
}
