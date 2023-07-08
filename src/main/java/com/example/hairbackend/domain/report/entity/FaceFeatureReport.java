package com.example.hairbackend.domain.report.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.face.entity.Enum.FaceFeatureType;
import com.example.hairbackend.domain.face.entity.Enum.FaceTempleType;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class FaceFeatureReport extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "face_feature_report_id")
    private Long id;

    @Enumerated(EnumType.STRING)
    private FaceFeatureType faceFeatureType;

    private String imgUrl;

    private String title;
    private String description;
}
