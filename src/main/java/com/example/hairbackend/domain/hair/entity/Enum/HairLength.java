package com.example.hairbackend.domain.hair.entity.Enum;

public enum HairLength {
    LONG("긴머리"),
    MEDIUM("중단발"),
    ABOVE_CHIN("턱 위 기장"),
    BELOW_CHIN("턱 밑 기장"),
    SHORT("숏컷");

    private final String name;

    HairLength(String name) {
        this.name = name;
    }

    public String getName() {
        return name();
    }
    }
