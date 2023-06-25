package com.example.hairbackend.domain.report.entity;

public enum FaceRatioType {
    LONG("긴형"),
    NORMAL("보통"),
    SHORT("짧은형");

    private final String name;

    FaceRatioType(String name) {
        this.name = name;
    }

    public String getCode() {
        return name();
    }
}
