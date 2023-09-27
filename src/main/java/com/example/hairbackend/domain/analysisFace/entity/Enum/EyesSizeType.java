package com.example.hairbackend.domain.analysisFace.entity.Enum;

public enum EyesSizeType {
    LARGE("큰 눈"),
    NORMAL("적절한 크기 눈"),
    SMALL("작은 눈");

    private final String name;

    EyesSizeType(String name){
        this.name = name;
    }
}
