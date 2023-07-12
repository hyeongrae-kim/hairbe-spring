package com.example.hairbackend.presentation.face.response;

import com.example.hairbackend.application.face.dto.FacePointDto;
import com.example.hairbackend.domain.face.entity.FacePoint;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class FacePointResponse {
    private int upper_y;
    private int middle_y;
    private int lower_y;
    private int bottom_y;
    private int lib_y;
    private int face_left_x;
    private int face_right_x;
    private int eye_x;
    private int eye_y;

    public static FacePointResponse from(FacePointDto facePoint){
        return FacePointResponse.builder()
                .upper_y(facePoint.getUpper_y())
                .middle_y(facePoint.getMiddle_y())
                .lower_y(facePoint.getLower_y())
                .bottom_y(facePoint.getBottom_y())
                .lib_y(facePoint.getLib_y())
                .face_left_x(facePoint.getFace_left_x())
                .face_right_x(facePoint.getFace_right_x())
                .eye_x(facePoint.getEye_x())
                .eye_y(facePoint.getEye_y())
                .build();
    }

}
