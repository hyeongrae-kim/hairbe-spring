package com.example.hairbackend.domain.report.entity;

public enum FaceShapeType {
    SQUARE("사각형"),
    OVAL("계란형"),
    ROUND("둥근형"),
    DIAMOND("육각형"),
    TRIANGLE("역삼각형"),
    PEANUT("땅콩형"),
    HEART("하트형");

    private final String name;

    FaceShapeType(String name) {
        this.name = name;
    }

    public String getCode() {
        return name();
    }
}