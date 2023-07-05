package com.example.hairbackend.domain.report.entity;

import com.example.hairbackend.domain.face.entity.*;
import com.example.hairbackend.domain.user.entity.User;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DetailReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "detail_report_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @OneToOne
    @JoinColumn(name = "face_analysis_id")
    private FaceAnalysis faceAnalysis;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "face_shape_report_id")
    private FaceShapeReport faceShapeReport;

    // 상중하 분석
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "face_ratio_report_id")
    private FaceRatioReport faceRatioReport;

    // 이목구비 분석
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "face_feature_report_id")
    private FaceFeatureReport faceFeatureReport;

//    private Style



    @Builder
    public DetailReport(User user, FaceShapeReport faceShapeReport, FaceAnalysis faceAnalysis){
        this.user = user;
        this.faceShapeReport = faceShapeReport;
        this.faceAnalysis = faceAnalysis;
    }

    public void setUser(User user){
        this.user = user;
    }

}
