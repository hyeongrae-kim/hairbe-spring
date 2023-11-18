package com.example.hairbackend.domain.analysisFace.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.user.entity.User;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class FaceAnalysis extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "face_analysis_id")
    private Long id;

    @OneToOne
    @JoinColumn(name = "face_image_id")
    private FaceImage faceImage;

    @OneToOne
    @JoinColumn(name = "face_point_id")
    private FacePoint facePoint;

    @Embedded
    private FaceRatio faceRatio;

    @Embedded
    private FaceFeature faceFeature;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Builder
    public FaceAnalysis(FaceImage faceImage, FaceRatio faceRatio, FaceFeature faceFeature, FacePoint facePoint, User user){
        this.faceImage = faceImage;
        this.faceRatio = faceRatio;
        this.facePoint = facePoint;
        this.faceFeature = faceFeature;
        this.user = user;
    }


}
