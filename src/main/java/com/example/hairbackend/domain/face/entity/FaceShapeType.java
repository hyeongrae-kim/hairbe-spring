package com.example.hairbackend.domain.face.entity;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.Arrays;
import java.util.Optional;

public enum FaceShapeType {
    SQUARE("사각형", JawShapeType.SQUARE, true),
    OVAL("계란형", JawShapeType.OVAL, false),
    ROUND("둥근형", JawShapeType.ROUND, false),
    DIAMOND("육각형", JawShapeType.DIAMOND, false),
    TRIANGLE("역삼각형", JawShapeType.TRIANGLE, true),
    PEANUT("땅콩형", JawShapeType.SQUARE, true),
    HEART("하트형", JawShapeType.DIAMOND, true);

    private final String name;
    private final JawShapeType jawShape;
    private final Boolean cheekbone;


    public String getName() {
        return name();
    }

    FaceShapeType(String name,JawShapeType jawShape, Boolean cheekbone) {
        this.name = name;
        this.jawShape = jawShape;
        this.cheekbone = cheekbone;
    }

    public static FaceShapeType find(JawShapeType jawShape, Boolean cheekbone) {
        return Arrays.stream(values())
                .filter(accountStatus -> accountStatus.jawShape.equals(jawShape))
                .filter(accountStatus -> accountStatus.cheekbone.equals(cheekbone))
                .findAny()
                .orElse(null);
    }
//    @JsonCreator
//    public static FaceShapeType fromValue(String value) {
//        return Arrays.stream(FaceShapeType.values())
//                .filter(type -> type.toString().equals(value))
//                .findAny()
//                .orElseThrow(() -> new IllegalArgumentException("존재하지않는 얼굴형입니다."));
//    }
}