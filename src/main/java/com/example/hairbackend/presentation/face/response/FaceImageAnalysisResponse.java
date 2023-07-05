package com.example.hairbackend.presentation.face.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class FaceImageAnalysisResponse {
    @JsonProperty("face_ratio")
    private FaceRatioResponse faceRatio;
    @JsonProperty("face_point")
    private FacePointResponse facePoint;
    @JsonProperty("face_feature")
    private FaceFeatureResponse faceFeature;
    @JsonProperty("image")
    private String image;
}
