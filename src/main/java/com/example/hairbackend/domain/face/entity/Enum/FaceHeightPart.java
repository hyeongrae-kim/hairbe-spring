package com.example.hairbackend.domain.face.entity.Enum;

import java.util.Arrays;

public enum FaceHeightPart {
    UPPER("상안부"),
    MIDDLE("중안부"),
    LOWER("하안부");

    private final String name;
    public String getName() {
        return name();
    }

    FaceHeightPart(String name) {
        this.name = name;
    }

//    public static FaceHeightPart findValue(String value) {
//        return Arrays.stream(FaceHeightPart.values())
//                .filter(type -> type.toString().equals(value))
//                .findFirst()
//                .orElseThrow(() -> new IllegalArgumentException("존재하지않는 얼굴 부위입니다."));
//    }
}
