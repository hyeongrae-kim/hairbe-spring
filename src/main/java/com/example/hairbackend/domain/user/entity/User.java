package com.example.hairbackend.domain.user.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.face.entity.FaceImage;
import com.example.hairbackend.domain.face.entity.FaceRatio;
import com.example.hairbackend.domain.report.entity.DetailReport;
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

//    @OneToMany(mappedBy = "user")
//    private List<FaceImage> faceImages = new ArrayList<>();
//
//    @OneToMany(mappedBy = "user")
//    private List<FaceRatio> faceRatios = new ArrayList<>();

    @OneToMany(mappedBy = "user")
    private List<DetailReport> detailReports = new ArrayList<>();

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
        public void addDetailReport(DetailReport detailReport){
        this.detailReports.add(detailReport);
        detailReport.setUser(this);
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
