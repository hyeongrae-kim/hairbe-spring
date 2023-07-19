package com.example.hairbackend.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@Slf4j
@Component
public class FirebaseInitializer {
    @Value("${fcm.key.path}")
    private String FCM_PRIVATE_KEY_PATH;

    @Value("${fcm.key.json}")
    private String FCM_PRIVATE_KEY_JSON;

    @Value("${fcm.key.scope}")
    private String fireBaseScope;

    @PostConstruct
    public void init() {
        try {
            InputStream serviceAccount;
            FirebaseOptions options;
            log.info(FCM_PRIVATE_KEY_PATH);
            System.out.println(FCM_PRIVATE_KEY_PATH);


            if (FCM_PRIVATE_KEY_PATH != null && !FCM_PRIVATE_KEY_PATH.isEmpty()) {
                serviceAccount = new ClassPathResource(FCM_PRIVATE_KEY_PATH).getInputStream();
                options = new FirebaseOptions.Builder()
                        .setCredentials(GoogleCredentials.fromStream(serviceAccount).createScoped(List.of(fireBaseScope)))
                        .build();
            } else if (FCM_PRIVATE_KEY_JSON != null && !FCM_PRIVATE_KEY_JSON.isEmpty()) {
                serviceAccount = new ByteArrayInputStream(FCM_PRIVATE_KEY_JSON.getBytes());
                options = new FirebaseOptions.Builder()
                        .setCredentials(GoogleCredentials.fromStream(serviceAccount).createScoped(List.of(fireBaseScope)))
                        .build();
            } else {
                throw new IllegalArgumentException("FCM private key not provided. Please provide either 'fcm.key.path' or 'fcm.key.json' property.");
            }

            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
                log.info("Firebase application has been initialized");
            }
        }catch (IOException e) {
            log.error(e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }
}