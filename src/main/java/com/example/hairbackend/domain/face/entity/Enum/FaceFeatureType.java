package com.example.hairbackend.domain.face.entity.Enum;

public enum FaceFeatureType {

    LARGE_EYE("큰 눈"),
    WELL_PROPORTIONED("적절한 크기 눈"),
    SMALL_EYE("작은 눈");

    private final String name;

    FaceFeatureType(String name){
        this.name = name;
    }
}
