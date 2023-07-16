package com.example.hairbackend.domain.face.entity.Enum;

import java.util.Arrays;

public enum FaceHeightType {
    LONG("긴"),
    SHORT("짧은"),
    NORMAL("적절한");

    private final String name;
    public String getName() {
        return name();
    }

    FaceHeightType(String name) {
        this.name = name;
    }

//    public static FaceHeightType findValue(String value) {
//        return Arrays.stream(FaceHeightType.values())
//                .filter(type -> type.toString().equals(value))
//                .findFirst()
//                .orElseThrow(() -> new IllegalArgumentException("존재하지않는 길이입니다."));
//    }
}
