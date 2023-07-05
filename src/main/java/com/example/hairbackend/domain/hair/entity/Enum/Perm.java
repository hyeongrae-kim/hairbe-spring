package com.example.hairbackend.domain.hair.entity.Enum;

public enum Perm {
    STRAIGHT("스트레이트펌"),
    THIN("얇은 펌"),
    THICK("굵은 펌");

    private final String name;

    Perm(String name) {
        this.name = name;
    }

    public String getName() {
        return name();
    }
}
