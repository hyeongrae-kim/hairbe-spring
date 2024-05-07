//package com.example.hairbackend.infrastructure.restapi;
//
//import java.io.IOException;
//import java.net.URI;
//import java.net.http.HttpClient;
//import java.net.http.HttpRequest;
//import java.net.http.HttpResponse;
//import java.net.http.HttpRequest.BodyPublishers;
//import java.util.HashMap;
//import java.util.Map;
//
//import com.example.hairbackend.application.editor.EditorRequestService;
//import com.example.hairbackend.domain.editor.entity.EditorRequest;
//import com.example.hairbackend.domain.notification.NotificationService;
//import com.example.hairbackend.domain.user.entity.Language;
//import com.example.hairbackend.domain.user.entity.User;
//import com.example.hairbackend.domain.user.service.UserService;
//import com.example.hairbackend.infrastructure.messaging.MqMessage;
//import com.example.hairbackend.infrastructure.messaging.notification.NotificationMessage;
//import com.example.hairbackend.infrastructure.messaging.rabbitmq.MqRespMessage;
//import com.fasterxml.jackson.databind.ObjectMapper; // Jackson 라이브러리를 사용
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Component;
//
//@Component
//@RequiredArgsConstructor
//public class RestApiSender {
//    private final NotificationService notificationService;
//    private final UserService userService;
//    private final EditorRequestService editorRequestService;
//    public void sendToRestApi(MqMessage mqMessage, String apiUrl) {
//        // ObjectMapper 인스턴스 생성
//        ObjectMapper objectMapper = new ObjectMapper();
//
//        try {
//            // MqMessage 객체를 JSON 문자열로 변환
//            String json = objectMapper.writeValueAsString(mqMessage);
//
//            // HttpClient 생성
//            HttpClient client = HttpClient.newHttpClient();
//
//            // HttpRequest 생성
//            HttpRequest request = HttpRequest.newBuilder()
//                    .uri(URI.create(apiUrl))
//                    .header("Content-Type", "application/json")
//                    .POST(BodyPublishers.ofString(json))
//                    .build();
//
//            // 요청 전송 및 응답 받기
//            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
//            MqRespMessage mqRespMessage = RestApiSender.convertJsonToMqRespMessage(response);
//
//            String token = mqRespMessage.getToken();
//            String imageName = mqRespMessage.getImage_name();
//
//            User user = userService.getUserByToken(token);
//            Language language = user.getLanguage();
//
//            EditorRequest editorRequest = editorRequestService.updateCompleteByMqRespMsg(mqRespMessage);
//
//            Map<String, String> msgData = new HashMap<>();
//            if(editorRequest.getComplete()){
//                msgData.put("type", "editor");
//                msgData.put("status", "success");
//                msgData.put("imgName", imageName);
//            } else{
//                msgData.put("type", "editor");
//                msgData.put("status", "false");
//                msgData.put("imgName", imageName);
//            }
//
//            String title = NotificationMessage.EDIT_COMPLETE_TITLE;
//            String content = NotificationMessage.EDIT_COMPLETE_CONTENT;
//            if (language.equals(Language.EN)) {
//                title = NotificationMessage.EDIT_COMPLETE_TITLE_EN;
//                content = NotificationMessage.EDIT_COMPLETE_CONTENT_EN;
//            }
//
//            notificationService.sendNotificationWithDataMessage(token, "", title, content, msgData);
//
//            System.out.println("Response status code: " + response.statusCode());
//            System.out.println("Response body: " + response.body());
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    static public MqRespMessage convertJsonToMqRespMessage(HttpResponse<String> response) {
//        ObjectMapper objectMapper = new ObjectMapper();
//        MqRespMessage mqRespMessage = null;
//        try {
//            // JSON 문자열을 MqRespMessage 객체로 변환
//            mqRespMessage = objectMapper.readValue(response.body(), MqRespMessage.class);
//        } catch (IOException e) {
//            e.printStackTrace();
//            System.out.println("Error converting JSON to MqRespMessage");
//        }
//        return mqRespMessage;
//    }
//}