package com.example.hairbackend.presentation.face.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class FaceAnalysisResponce {
    private FaceRatioResponse faceRatio;
    private FacePointResponse facePoint;
    private FaceFeatureResponse faceFeature;
    private String image;

}
