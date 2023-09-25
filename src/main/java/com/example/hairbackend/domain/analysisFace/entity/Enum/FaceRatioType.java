package com.example.hairbackend.domain.analysisFace.entity.Enum;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum FaceRatioType {
    // 긴 / 짧은 , 상 / 중 / 하안부 각각 ENUM으로 구분해야할까?
    LONG_UPPER("긴 상안부", FaceHeightType.LONG, FaceHeightPart.UPPER),
    SHORT_UPPER("짧은 상안부", FaceHeightType.SHORT, FaceHeightPart.UPPER),
    LONG_MIDDLE("긴 중안부", FaceHeightType.LONG, FaceHeightPart.MIDDLE),
    SHORT_MIDDLE("짧은 중안부", FaceHeightType.SHORT, FaceHeightPart.MIDDLE),
    LONG_LOWER("긴 하안부", FaceHeightType.LONG, FaceHeightPart.LOWER),
    SHORT_LOWER("짧은 하안부", FaceHeightType.SHORT, FaceHeightPart.LOWER),
    WELL_PROPORTIONED("비율 적절한", FaceHeightType.NORMAL, null);

    private final String name;
    private final FaceHeightType type;
    private final FaceHeightPart part;

    FaceRatioType(String name, FaceHeightType faceHeightType, FaceHeightPart faceHeightPart) {
        this.name = name;
        this.type = faceHeightType;
        this.part = faceHeightPart;
    }

    public static FaceRatioType find(FaceHeightType faceHeightType, FaceHeightPart faceHeightPart) {
        return Arrays.stream(FaceRatioType.values())
                .filter(type -> type.getType().equals(faceHeightType))
                .filter(type -> type.getPart().equals(faceHeightPart))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("존재하지않는 얼굴특징입니다."));
    }
}
