package com.example.hairbackend.domain.hair.entity.Enum;

public enum Bang {
    FULL("풀뱅"),
    CHOPPY("처피뱅"),
    LONG_SIDE("긴 사이드뱅"),
    MEDIUM_SIDE("중간 사이드뱅"),
    SHORT_SIDE("짧은 사이드뱅"),
    INNER("이너뱅"),
    NONE("없음");

    private final String name;

    Bang(String name) {
        this.name = name;
    }

    public String getName() {
        return name();
    }
}
