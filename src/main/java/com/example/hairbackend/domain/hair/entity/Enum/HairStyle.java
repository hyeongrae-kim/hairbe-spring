package com.example.hairbackend.domain.hair.entity.Enum;

public enum HairStyle {
    LENGTH_LONG("긴머리", Category.LENGTH),
    LENGTH_MEDIUM("중단발", Category.LENGTH),
    LENGTH_ABOVE_CHIN("턱 위 기장 단발", Category.LENGTH),
    LENGTH_AROUND_CHIN("턱 선 기장 단발", Category.LENGTH),
    LENGTH_BELOW_CHIN("턱 밑 기장 단발", Category.LENGTH),
    LENGTH_SHORT("숏컷", Category.LENGTH),

    BANG_FULL("풀뱅", Category.BANG),
    BANG_SEE_THROUGH("시스루뱅", Category.BANG),
    BANG_CHOPPY("처피뱅", Category.BANG),
    BANG_LONG_SIDE("긴 사이드뱅", Category.BANG),
    BANG_MEDIUM_SIDE("중간 사이드뱅", Category.BANG),
    BANG_SHORT_SIDE("짧은 사이드뱅", Category.BANG),
    BANG_INNER("이너뱅", Category.BANG),
    BANG_NONE("없음", Category.BANG),

    LAYERED_NONE("원랭스 컷", Category.LAYERED),
    LAYERED_END("끝단 레이어드", Category.LAYERED),
    LAYERED_MUCH("층이 많은 레이어드", Category.LAYERED),

    PERM_STRAIGHT("스트레이트펌", Category.PERM),
    PERM_HIPPY("히피 펌", Category.PERM),
    PERM_THICK("굵은 펌", Category.PERM);

    private final String name;
    private final Category category;

    HairStyle(String name, Category category) {
        this.name = name;
        this.category = category;
    }

    public String getName() {
        return name();
    }
    public Category getCategory() {
        return category;
    }
}