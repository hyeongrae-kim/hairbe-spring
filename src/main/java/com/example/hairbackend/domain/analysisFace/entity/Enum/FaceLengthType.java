package com.example.hairbackend.domain.analysisFace.entity.Enum;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.Arrays;

public enum FaceLengthType {
    LONG("긴형"),
    NORMAL("보통"),
    SHORT("짧은형");

    private final String name;

    FaceLengthType(String name) {
        this.name = name;
    }

    public String getName() {
        return name();
    }

    @JsonCreator
    public static FaceLengthType findValue(String value) {
        return Arrays.stream(FaceLengthType.values())
                .filter(type -> type.toString().equals(value))
                .findAny()
                .orElseThrow(() -> new IllegalArgumentException("존재하지않는 얼굴비율타입입니다."));
    }
}
