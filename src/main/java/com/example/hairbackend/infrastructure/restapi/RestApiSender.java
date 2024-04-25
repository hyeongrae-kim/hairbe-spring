package com.example.hairbackend.infrastructure.restapi;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;

import com.example.hairbackend.infrastructure.messaging.MqMessage;
import com.fasterxml.jackson.databind.ObjectMapper; // Jackson 라이브러리를 사용

public class RestApiSender {
    static public void sendToRestApi(MqMessage mqMessage, String apiUrl) {
        // ObjectMapper 인스턴스 생성
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            // MqMessage 객체를 JSON 문자열로 변환
            String json = objectMapper.writeValueAsString(mqMessage);

            // HttpClient 생성
            HttpClient client = HttpClient.newHttpClient();

            // HttpRequest 생성
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl))
                    .header("Content-Type", "application/json")
                    .POST(BodyPublishers.ofString(json))
                    .build();

            // 요청 전송 및 응답 받기
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("Response status code: " + response.statusCode());
            System.out.println("Response body: " + response.body());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}