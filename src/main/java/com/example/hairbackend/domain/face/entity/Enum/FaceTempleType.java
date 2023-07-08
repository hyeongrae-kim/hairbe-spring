package com.example.hairbackend.domain.face.entity.Enum;

public enum FaceTempleType {
    WIDE("관자놀이 여백이 넓은"),
    WELL_PROPORTIONED("비율 적절한");

    private final String name;

    FaceTempleType(String name){
        this.name = name;
    }
}
