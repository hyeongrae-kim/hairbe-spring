package com.example.hairbackend.domain.face.entity.Enum;

import java.util.Arrays;

public enum FaceRatioType {
    // 긴 / 짧은 , 상 / 중 / 하안부 각각 ENUM으로 구분해야할까?
    LONG_UPPER("긴 상안부"),
    SHORT_UPPER("짧은 상안부"),
    LONG_MIDDLE("긴 중안부"),
    SHORT_MIDDLE("짧은 중안부"),
    LONG_LOWER("긴 하안부"),
    SHORT_LOWER("짧은 하안부"),
    WELL_PROPORTIONED("비율 적절한");

    private final String name;
    public String getName() {
        return name();
    }

    FaceRatioType(String name) {
        this.name = name;
    }
}
