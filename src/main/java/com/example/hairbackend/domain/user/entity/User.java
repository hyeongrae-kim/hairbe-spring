package com.example.hairbackend.domain.user.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.face.entity.FaceImage;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.UUID;

@Getter
@NoArgsConstructor
@Entity
public class User extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "users_id")
    private Long id;
    private String name;
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(name = "authorities")
    private Role authorities;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "face_image_id")
    private FaceImage faceImage;


//    private FaceRatio faceRatio;
//    private FaceFeatures faceFeatures;

    @Builder
    public User(String name, String password, Role authorities) {
        this.name = name;
        this.password = password;
        this.authorities = authorities;
    }

    public User updatePassword(String password){
        this.password = password;
        return this;
    }

    public static User anonymousUser(){
        String name = String.valueOf(UUID.randomUUID());
        return User.builder()
                .name(name)
                .authorities(Role.ANONYMOUS)
                .build();
    }
}
