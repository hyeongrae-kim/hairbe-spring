package com.example.hairbackend.presentation.face.response;

import com.example.hairbackend.domain.face.entity.FaceRatio;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FaceRatioResponse {
    private Float upperFace;
    private Float midFace;
    private Float lowerFace;
    private Float templeRatio;
    private Float faceWidth;
    private Float faceHeight;
    private Float eyesRatio;
    private Float philtrumRatio;
}