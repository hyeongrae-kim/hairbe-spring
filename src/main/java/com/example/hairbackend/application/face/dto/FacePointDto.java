package com.example.hairbackend.application.face.dto;

import com.example.hairbackend.domain.face.entity.FacePoint;
import com.example.hairbackend.domain.face.entity.FaceRatio;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FacePointDto {
    private int upper_y;
    private int middle_y;
    private int lower_y;
    private int bottom_y;
    private int lib_y;
    private int face_left_x;
    private int face_right_x;
    private int eye_x;
    private int eye_y;

    public FacePoint toEntity(){
        return FacePoint.builder()
                .upper_y(upper_y)
                .middle_y(middle_y)
                .lower_y(lower_y)
                .bottom_y(bottom_y)
                .lib_y(lib_y)
                .face_left_x(face_left_x)
                .face_right_x(face_right_x)
                .eye_x(eye_x)
                .eye_y(eye_y)
                .build();
    }
}
