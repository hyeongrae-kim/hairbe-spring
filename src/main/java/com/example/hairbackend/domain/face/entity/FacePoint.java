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
@Entity
public class FacePoint extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "face_point_id")
    private Long id;
    private Integer upper_y;
    private Integer middle_y;
    private Integer lower_y;
    private Integer bottom_y;
    private Integer lib_y;
    private Integer face_left_x;
    private Integer face_right_x;
    private Integer eye_x;
    private Integer eye_y;

    @Builder
    public FacePoint(Integer upper_y, Integer middle_y, Integer lower_y, Integer bottom_y, Integer lib_y, Integer face_left_x, Integer face_right_x, Integer eye_x, Integer eye_y){
        this.upper_y = upper_y;
        this.middle_y = middle_y;
        this.lower_y = lower_y;
        this.bottom_y = bottom_y;
        this.lib_y = lib_y;
        this.face_left_x = face_left_x;
        this.face_right_x = face_right_x;
        this.eye_x = eye_x;
        this.eye_y = eye_y;
    }

}
