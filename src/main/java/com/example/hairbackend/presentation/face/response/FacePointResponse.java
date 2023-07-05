package com.example.hairbackend.presentation.face.response;

import com.example.hairbackend.domain.face.entity.FacePoint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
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

}
