package com.example.hairbackend.domain.hair.entity.Enum;

import com.example.hairbackend.domain.user.entity.Language;

public enum HairStyle {
    LENGTH_LONG("긴머리","Long Hair", Category.LENGTH),
    LENGTH_MEDIUM("중단발","Shoulder-Length Hair", Category.LENGTH),
    LENGTH_ABOVE_CHIN("턱 위 기장 단발", "chin-length haircut", Category.LENGTH),
    LENGTH_AROUND_CHIN("턱 선 기장 단발", "jaw-length haircut", Category.LENGTH),
    LENGTH_BELOW_CHIN("턱 밑 기장 단발", "below the chin-length haircut", Category.LENGTH),
    LENGTH_SHORT("숏컷", "Short Hair", Category.LENGTH),

    BANG_FULL("풀뱅","full bangs", Category.BANG),
    BANG_SEE_THROUGH("시스루뱅", "wispy bangs", Category.BANG),
    BANG_CHOPPY("처피뱅", "baby bangs", Category.BANG),
    BANG_LONG_SIDE("긴 사이드뱅", "long side bangs", Category.BANG),
    BANG_MEDIUM_SIDE("중간 사이드뱅", "center-parted bangs", Category.BANG),
    BANG_SHORT_SIDE("짧은 사이드뱅", "short side bangs", Category.BANG),
    BANG_INNER("이너뱅", "Baby hair bangs", Category.BANG),
    BANG_NONE("없음", "no bangs", Category.BANG),

    LAYERED_NONE("원랭스 컷", "one-length haircut", Category.LAYERED),
    LAYERED_END("끝단 레이어드", "layered ends haircut", Category.LAYERED),
    LAYERED_MUCH("층이 많은 레이어드", "heavily layered haircut", Category.LAYERED),

    PERM_STRAIGHT("스트레이트펌", "straightening perm", Category.PERM),
    PERM_HIPPY("히피 펌", "thin perm", Category.PERM),
    PERM_THICK("굵은 펌", "large curl perm", Category.PERM);
    private final String nameKorean;
    private final String nameEnglish;
    private final Category category;

    HairStyle(String nameKorean, String nameEnglish, Category category) {
        this.nameKorean = nameKorean;
        this.nameEnglish = nameEnglish;
        this.category = category;
    }

    public String getName(Language language) {
        return (language == Language.KO) ? nameKorean : nameEnglish;
    }
    public Category getCategory() {
        return category;
    }
}