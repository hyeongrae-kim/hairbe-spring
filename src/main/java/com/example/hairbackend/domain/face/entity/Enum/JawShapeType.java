package com.example.hairbackend.domain.face.entity.Enum;

public enum JawShapeType {
    SQUARE("사각형"),
    OVAL("계란형"),
    ROUND("둥근형"),
    DIAMOND("육각형"),
    TRIANGLE("역삼각형");
    private final String name;

    JawShapeType(String name) {
        this.name = name;
    }

    public String getCode() {
        return name();
    }
}
