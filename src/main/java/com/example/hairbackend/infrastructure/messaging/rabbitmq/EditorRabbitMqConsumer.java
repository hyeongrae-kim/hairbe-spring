package com.example.hairbackend.infrastructure.messaging.rabbitmq;

import com.example.hairbackend.application.editor.EditorRequestService;
import com.example.hairbackend.config.RabbitMqName;
import com.example.hairbackend.domain.editor.entity.EditorRequest;
import com.example.hairbackend.domain.notification.NotificationService;
import com.example.hairbackend.domain.user.entity.Language;
import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.service.UserService;
import com.example.hairbackend.infrastructure.messaging.notification.NotificationMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.*;


@Slf4j
@Component
@RequiredArgsConstructor
public class EditorRabbitMqConsumer {
    private final NotificationService notificationService;
    private final UserService userService;
    private final EditorRequestService editorRequestService;

    @RabbitHandler
    @RabbitListener(queues = RabbitMqName.QUEUE_EDITOR_RESPONSE, containerFactory = "defaultRabbitListenerContainerFactory")
    public void receiveDefaultHost(LinkedHashMap<String, Object> message) {
        log.info(message.toString());
        validateMessage(message);

        String token = message.get("token").toString();
        User user = userService.getUserByToken(token);
        Language language = user.getLanguage();

        String title = NotificationMessage.EDIT_COMPLETE_TITLE;
        String content = NotificationMessage.EDIT_COMPLETE_CONTENT;
        if (language.equals(Language.EN)) {
            title = NotificationMessage.EDIT_COMPLETE_TITLE_EN;
            content = NotificationMessage.EDIT_COMPLETE_CONTENT_EN;
        }

        Map<String, String> msgData = new HashMap<>();

        // 구 버전 처리
        if (message.get("img_url") != null) {
            msgData.put("type", "editor");
            if (message.get("message_id") != null){
                msgData.put("key", message.get("message_id").toString());
            }
            msgData.put("img_url", message.get("img_url").toString());

            if (message.get("message_id") != null && message.get("message_id").toString().equals("Bald_msg")){
                notificationService.sendMessageByToken(token, "",msgData);
            } else {
                notificationService.sendNotificationWithDataMessage(token, "", title, content,msgData);
            }
        } else {
            if(message.get("image_name")==null){
                log.warn("RabbitMq - 요청값에 image_name이 비어있습니다.");
                return;
            }

            String imageName = message.get("image_name").toString();
            if (message.get("status").toString().equals("Error")) {
                log.warn("RabbitMQ - 요청값이 에러로 반환되었습니다. image_name: " + imageName);
                editorRequestService.updateHasErrorByImageName(imageName);
                return;
            }

            EditorRequest editorRequest = editorRequestService.updateCompleteByImageName(imageName);
            if (editorRequest.getComplete()) {
                msgData.put("type", "editor");
                msgData.put("status", "success");
                msgData.put("imgName", imageName);
            } else {
                editorRequestService.updateHasErrorByImageName(imageName);
                log.warn("RabbitMQ - 요청 결과 이미지의 일부 혹은 전체가 저장되지 않았습니다. image_name: " + imageName);
                return;
            }
            notificationService.sendNotificationWithDataMessage(token, "", title, content, msgData);
        }
    }

//    @RabbitHandler
//    @RabbitListener(queues = RabbitMqName.QUEUE_EDITOR_RESPONSE, containerFactory = "updateRabbitListenerContainerFactory")
//    public void receiveUpdateHost(LinkedHashMap<String, Object> message) {
//        log.info(message.toString());
//        validateMessage(message);
//
//        String token = message.get("token").toString();
//        User user = userService.getUserByToken(token);
//        Language language = user.getLanguage();
//
//        String title = NotificationMessage.EDIT_COMPLETE_TITLE;
//        String content = NotificationMessage.EDIT_COMPLETE_CONTENT;
//        if (language.equals(Language.EN)) {
//            title = NotificationMessage.EDIT_COMPLETE_TITLE_EN;
//            content = NotificationMessage.EDIT_COMPLETE_CONTENT_EN;
//        }
//
//        Map<String, String> msgData = new HashMap<>();
//
//        // 구 버전 처리
//        if (message.get("img_url") != null) {
//            msgData.put("type", "editor");
//            if (message.get("message_id") != null){
//                msgData.put("key", message.get("message_id").toString());
//            }
//            msgData.put("img_url", message.get("img_url").toString());
//
//            if (message.get("message_id") != null && message.get("message_id").toString().equals("Bald_msg")){
//                notificationService.sendMessageByToken(token, "",msgData);
//            } else {
//                notificationService.sendNotificationWithDataMessage(token, "", title, content,msgData);
//            }
//        } else {
//            if(message.get("image_name")==null){
//                log.warn("RabbitMq - 요청값에 image_name이 비어있습니다.");
//                return;
//            }
//
//            String imageName = message.get("image_name").toString();
//            if (message.get("status").toString().equals("Error")) {
//                log.warn("RabbitMQ - 요청값이 에러로 반환되었습니다. image_name: " + imageName);
//                editorRequestService.updateHasErrorByImageName(imageName);
//                return;
//            }
//
//            EditorRequest editorRequest = editorRequestService.updateCompleteByImageName(imageName);
//            if (editorRequest.getComplete()) {
//                msgData.put("type", "editor");
//                msgData.put("status", "success");
//                msgData.put("imgName", imageName);
//            } else {
//                editorRequestService.updateHasErrorByImageName(imageName);
//                log.warn("RabbitMQ - 요청 결과 이미지의 일부 혹은 전체가 저장되지 않았습니다. image_name: " + imageName);
//                return;
//            }
//            notificationService.sendNotificationWithDataMessage(token, "", title, content, msgData);
//        }
//    }

    private void validateMessage(LinkedHashMap<String, Object> message) {
        if (message.isEmpty()) {
            log.warn("RabbitMq - editor 메시지가 존재하지 않습니다");
            throw new IllegalArgumentException("message cannot be empty");
        }
    }
}