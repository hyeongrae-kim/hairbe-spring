package com.example.hairbackend.domain.face.entity;

import com.example.hairbackend.domain.common.BaseEntity;
import com.example.hairbackend.domain.user.entity.User;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Embeddable
public class FaceRatio {
    private Float upperFace;
    private Float midFace;
    private Float lowerFace;
    private Float templeRatio;
    private Float faceWidth;
    private Float faceHeight;
    private Float eyesRatio;
    private Float philtrumRatio;

    @Builder
    public FaceRatio(Float upperFace, Float midFace, Float lowerFace, Float templeRatio, Float faceWidth, Float faceHeight, Float eyesRatio, Float philtrumRatio){
        this.upperFace = upperFace;
        this.midFace = midFace;
        this.lowerFace = lowerFace;
        this.templeRatio = templeRatio;
        this.faceWidth = faceWidth;
        this.faceHeight = faceHeight;
        this.eyesRatio = eyesRatio;
        this.philtrumRatio = philtrumRatio;
    }

    public void update(FaceRatio faceRatio){
        this.upperFace = upperFace;
        this.midFace = midFace;
        this.lowerFace = lowerFace;
        this.templeRatio = templeRatio;
        this.faceWidth = faceWidth;
        this.faceHeight = faceHeight;
        this.eyesRatio = eyesRatio;
        this.philtrumRatio = philtrumRatio;
    }
}
