package com.example.hairbackend.domain.analysisFace.entity.Enum;

// 나중에 이목구비로 변경..???? 그래서 feature 인가
public enum FaceEyesSizeType {

    LARGE_EYE("큰 눈"),
    WELL_PROPORTIONED("적절한 크기 눈"),
    SMALL_EYE("작은 눈");

    private final String name;

    FaceEyesSizeType(String name){
        this.name = name;
    }
}
