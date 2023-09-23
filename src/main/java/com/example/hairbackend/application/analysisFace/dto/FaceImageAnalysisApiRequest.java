package com.example.hairbackend.application.analysisFace.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class FaceImageAnalysisApiRequest {
    @JsonProperty("face_ratio")
    private FaceRatioDto faceRatio;
    @JsonProperty("face_point")
    private FacePointDto facePoint;
    @JsonProperty("face_feature")
    private FaceFeatureDto faceFeature;
    @JsonProperty("image")
    private String image;
}
