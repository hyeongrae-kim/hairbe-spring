package com.example.hairbackend.infrastructure.messaging.rabbitmq;

import lombok.Data;
import lombok.Getter;

import java.util.List;

@Getter
@Data
public class MqRespMessage {
    private String status;
    private String token;
    private String image_name;
    private List<MqRespMessageResultImage> results;

//    public MqResponseMessage(String status, String token, String language, String image_name, List<MqResponseMessageResultImage> results){
//        this.status = status;
//        this.token = token;
//        this.language = language;
//        this.image_name = image_name;
//        this.results = results;
//    }
}