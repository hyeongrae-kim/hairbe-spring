package com.example.hairbackend.infrastructure.messaging;

import lombok.Data;
import lombok.Getter;

@Data
@Getter
public class MqMessage<T> {
    private T attr;
    private T requests;
    private String senderId;
    private String receiveId;

    public MqMessage(T attr, T requests, String senderId, String receiveId){
        this.attr = attr;
        this.requests = requests;
        this.senderId = senderId;
        this.receiveId = receiveId;
    }
}
