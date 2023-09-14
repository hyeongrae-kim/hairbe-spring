package com.example.hairbackend.infrastructure.messaging.editor;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class PresignedUrlObject {
    private String objectKey;
    private String presignedUrl;

    public static PresignedUrlObject create(String objectKey, String presignedUrl){
        PresignedUrlObject object = new PresignedUrlObject();
        object.objectKey = objectKey;
        object.presignedUrl = presignedUrl;
        return object;
    }
}
