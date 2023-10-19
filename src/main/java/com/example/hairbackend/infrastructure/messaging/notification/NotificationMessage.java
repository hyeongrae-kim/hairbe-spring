package com.example.hairbackend.infrastructure.messaging.notification;

public class NotificationMessage {
    private NotificationMessage() {
        throw new IllegalStateException("Constant class");
    }
    public static final String EDIT_COMPLETE_TITLE = "헤어생성이 완료되었어요!✨";
    public static final String EDIT_COMPLETE_CONTENT = "지금바로 변신한 모습을 확인해 보세요";
    public static final String EDIT_COMPLETE_TITLE_EN = "Hair creation is complete!✨";
    public static final String EDIT_COMPLETE_CONTENT_EN = "Check out the transformation right now";
}
