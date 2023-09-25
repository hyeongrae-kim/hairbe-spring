package com.example.hairbackend.domain.hair.entity.Enum;

public enum Bang {
    BANG_FULL("풀뱅"),
    BANG_SEE_THROUGH("시스루뱅"),
    BANG_CHOPPY("처피뱅"),
    BANG_LONG_SIDE("긴 사이드뱅"),
    BANG_MEDIUM_SIDE("중간 사이드뱅"),
    BANG_SHORT_SIDE("짧은 사이드뱅"),
    BANG_INNER("이너뱅"),
    BANG_NONE("없음");

    private final String name;

    Bang(String name) {
        this.name = name;
    }

    public String getName() {
        return name();
    }
}
