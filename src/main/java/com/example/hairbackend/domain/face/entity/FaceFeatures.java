package com.example.hairbackend.domain.face.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;


//@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class FaceFeatures extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "face_features_id")
    private Long id;
    private String faceFeature;
    private String faceHeightFeature;
    private String faceHeightPart;
    private String templeFeature;
    private String eyesFeature;
    private String philtrumFeature;
    private String jawShape;
    private String cheekbone;

    @Builder
    public FaceFeatures(String faceFeature, String faceHeightFeature, String faceHeightPart, String templeFeature, String eyesFeature, String philtrumFeature, String jawShape, String cheekbone){
        this.faceFeature = faceFeature;
        this.faceHeightFeature = faceHeightFeature;
        this.faceHeightPart = faceHeightPart;
        this.templeFeature = templeFeature;
        this.eyesFeature = eyesFeature;
        this.philtrumFeature = philtrumFeature;
        this.jawShape = jawShape;
        this.cheekbone = cheekbone;
    }
}
