package com.example.hairbackend.infrastructure.editer.messaging;

import lombok.*;
/*
* object : 보내고자 하는 데이터
* attr :  핵심 데이터는 아니지만 필요한 데이터 (나중에 필요할 것 같아 넣음)
* */
@Data
@Getter
public class Message<T> {

    private final String messageId;
    private final T object;
    private final String senderId;
    private final String receiverId;
    private final T attr;

    public Message(String messageId, T object, String senderId, String receiverId, T attr) {
        this.messageId = messageId;
        this.object = object;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.attr = attr;
    }
}