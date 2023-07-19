package com.example.hairbackend.domain.hair.entity.Enum;

public enum SentimentType {
    POSITIVE("긍정"),
    //    NEUTRAL("중립"),
    NEGATIVE("부정");

    private final String name;

    SentimentType(String name) {
        this.name = name;
    }

    public String getName() {
        return name();
    }
}
