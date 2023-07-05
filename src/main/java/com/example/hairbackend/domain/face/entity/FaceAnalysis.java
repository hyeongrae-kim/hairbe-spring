package com.example.hairbackend.domain.face.entity;

import com.example.hairbackend.domain.report.entity.DetailReport;
import com.example.hairbackend.domain.user.entity.User;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class FaceAnalysis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "face_analysis_id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @OneToOne
    @JoinColumn(name = "face_image_id")
    private FaceImage faceImage;
    @OneToOne
    @JoinColumn(name = "face_ratio_id")
    private FaceRatio faceRatio;
    @OneToOne
    @JoinColumn(name = "face_point_id")
    private FacePoint facePoint;
    @OneToOne
    @JoinColumn(name = "face_feature_id")
    private FaceFeature faceFeature;
    @OneToOne
    @JoinColumn(name = "detail_report_id")
    private DetailReport detailReport;

    @Builder
    public FaceAnalysis(FaceImage faceImage, FaceRatio faceRatio, FacePoint facePoint, FaceFeature faceFeature, DetailReport detailReport,User user){
        this.faceImage = faceImage;
        this.faceRatio = faceRatio;
        this.facePoint = facePoint;
        this.detailReport = detailReport;
        this.faceFeature = faceFeature;
        this.user = user;
    }


}
