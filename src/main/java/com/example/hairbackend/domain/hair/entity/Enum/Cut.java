package com.example.hairbackend.domain.hair.entity.Enum;

public enum Cut {
    ONE_LENGTH("원랭스 컷"),
    LAYERED_END("끝단 레이어드"),
    LAYERED_MORE("층 많이낸 레이어드"),
    HUSH("허쉬컷");

    private final String name;

    Cut(String name) {
        this.name = name;
    }

    public String getName() {
        return name();
    }
}
