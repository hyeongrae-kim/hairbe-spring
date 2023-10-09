package com.example.hairbackend.domain.analysisFace.entity;

import com.example.hairbackend.domain.common.BaseEntity;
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
    private String originalFilename;
    private String serverFilename;
    private String cropFilename;

    @Builder
        public FaceImage(String originalFilename,String serverFilename,String cropFilename,FacePoint facePoint, User user){
        this.originalFilename = originalFilename;
        this.serverFilename = serverFilename;
        this.cropFilename = cropFilename;
    }
}
