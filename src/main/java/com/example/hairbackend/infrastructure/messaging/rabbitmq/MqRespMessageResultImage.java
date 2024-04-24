package com.example.hairbackend.infrastructure.messaging.rabbitmq;

import lombok.Data;
import lombok.Getter;

@Getter
@Data
public class MqRespMessageResultImage {
    private int hairstyle_id;
    private String key;

//    public MqResponseMessageResultImage(String hairstyle_id, String key){
//        this.hairstyle_id = hairstyle_id;
//        this.key = key;
//    }
}
