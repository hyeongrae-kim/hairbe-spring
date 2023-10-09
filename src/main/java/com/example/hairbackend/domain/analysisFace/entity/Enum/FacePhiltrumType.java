package com.example.hairbackend.domain.analysisFace.entity.Enum;

public enum FacePhiltrumType {
    LONG("긴 인중"),
    WELL_PROPORTIONED("비율 적절한");

    private final String name;

    FacePhiltrumType(String name){
        this.name = name;
    }
}
