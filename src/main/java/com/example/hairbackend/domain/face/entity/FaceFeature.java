package com.example.hairbackend.domain.face.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.face.entity.Enum.*;
import com.example.hairbackend.domain.face.entity.Enum.FaceLengthType;
import com.example.hairbackend.domain.user.entity.User;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

//@Entity
@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class FaceFeature {//extends BaseEntity
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "face_features_id")
//    private Long id;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "user_id")
//    private User user;

    @Enumerated(EnumType.STRING)
    private FaceHeightType faceHeightType;
    @Enumerated(EnumType.STRING)
    private FaceHeightPart faceHeightPart;
    @Enumerated(EnumType.STRING)
    private FaceTempleType templeType;
    @Enumerated(EnumType.STRING)
    private EyesSizeType eyesType;
    private String philtrumType;
    @Enumerated(EnumType.STRING)
    private JawShapeType jawShape;
    private Boolean cheekbone;
    @Enumerated(EnumType.STRING)
    private FaceShapeType faceShapeType;
    @Enumerated(EnumType.STRING)
    private FaceLengthType faceLengthType;

    @Builder
    public FaceFeature(String faceType, String faceHeightType, String faceHeightPart, String templeType, String eyesType, String philtrumType, JawShapeType jawShape, Boolean cheekbone,FaceFeature faceFeature){
        this.faceHeightType = FaceHeightType.valueOf(faceHeightType);
        this.faceHeightPart = FaceHeightPart.valueOf(faceHeightPart);
        this.templeType = FaceTempleType.valueOf(templeType);
        this.eyesType = EyesSizeType.valueOf(eyesType);
        this.philtrumType = philtrumType;
        this.jawShape = jawShape;
        this.cheekbone = cheekbone;
        this.faceLengthType = FaceLengthType.valueOf(faceType);
    }

    public void updateJawAndCheekbone(JawShapeType jawShape, Boolean cheekbone){
        this.jawShape = jawShape;
        this.cheekbone = cheekbone;
        this.faceShapeType = FaceShapeType.find(jawShape,cheekbone);
    }
}
