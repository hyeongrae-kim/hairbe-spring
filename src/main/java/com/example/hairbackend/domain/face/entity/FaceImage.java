package com.example.hairbackend.domain.face.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.report.entity.DetailReport;
import com.example.hairbackend.domain.user.entity.User;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
public class FaceImage extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "face_image_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
    private String originalFilename;
    private String serverFilename;
    private String cropFilename;

    public void setUser(User user){
        this.user = user;
    }


    @Builder
        public FaceImage(String originalFilename,String serverFilename,String cropFilename, User user){
        this.originalFilename = originalFilename;
        this.serverFilename = serverFilename;
        this.cropFilename = cropFilename;
        this.user = user;
    }
}
