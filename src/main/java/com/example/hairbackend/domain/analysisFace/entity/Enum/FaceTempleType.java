package com.example.hairbackend.domain.analysisFace.entity.Enum;

public enum FaceTempleType {
    WIDE("관자놀이 여백이 넓은"),
    NORMAL("비율 적절한");

    private final String name;

    FaceTempleType(String name){
        this.name = name;
    }
}
