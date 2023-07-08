package com.example.hairbackend.domain.user.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.report.entity.UserFaceAnalysisResults;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@NoArgsConstructor
@Entity
public class User extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long id;
    private String name;
    @JsonIgnore
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "authorities")
    @JsonIgnore
    private Role authorities;

    private String phoneNumber;

    @OneToMany(mappedBy = "user")
    private List<UserFaceAnalysisResults> userFaceAnalysisResultsList = new ArrayList<>();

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
    // DetailReport 는 더 이상 저장하지 X
    // 따라서 사용자 검사 결과인 UserFaceAnalysisResults 를 연결
    public void addUserFaceAnalysisResults(UserFaceAnalysisResults userFaceAnalysisResults){
        this.userFaceAnalysisResultsList.add(userFaceAnalysisResults);
        userFaceAnalysisResults.setUser(this);
    }

//    public void addFaceImage(FaceImage faceImage){
//        this.faceImage.add(faceImage);
//        faceImage.setUser(this);
//    }
//
//    public void addFaceRatio(FaceRatio faceRatio){
//        this.faceRatio.add(faceRatio);
//        faceRatio.setUser(this);
//    }

    public static User anonymousUser(){
        String name = String.valueOf(UUID.randomUUID());
        return User.builder()
                .name(name)
                .authorities(Role.ANONYMOUS)
                .build();
    }
}
