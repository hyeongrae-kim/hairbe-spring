package com.example.hairbackend.application.report.util;

import com.example.hairbackend.domain.user.entity.Language;

import java.util.function.Function;

public enum PartReportTitle {
    EFFECTED_BY_TEXT(
            effectedBy -> effectedBy + "(이)가 영향을 미쳤어요.",
            effectedBy -> effectedBy + " had an effect."
    ),
    WRITTEN_ABOUT_TEXT(
            effectedBy -> "다양한 추천 이유 중, " + effectedBy + "의 특징을 반영해서 작성하였어요.",
            effectedBy -> "Among the various reasons for recommendation, it was written to reflect the characteristics of " + effectedBy + "."
    ),
    REASON_TITLE_RECOMMENDED(
            hairStyle -> "헤어비가 " + hairStyle + "을(를) 추천드리는 이유",
            hairStyle -> "Why we recommend HairBe " + hairStyle
    ),
    REASON_TITLE_NOT_RECOMMENDED(
            hairStyle -> "헤어비가 " + hairStyle + "을(를) 비추하는 이유",
            hairStyle -> "Why HairBe doesn't like " + hairStyle
    ),
    PREFERRED_STYLING_RECOMMENDED(
            hairStyle -> "이렇게 하면 " + hairStyle + "(이)가 더 어울릴 수 있어요",
            hairStyle -> "If you do this, " + hairStyle + " will look better"
    ),
    PREFERRED_STYLING_NOT_RECOMMENDED(
            hairStyle -> hairStyle + " 대신 할 수 있는 스타일",
            hairStyle -> hairStyle + " alternative style"
    );

    private final Function<String, String> messageInKorean;

    private final Function<String, String> messageInEnglish;

    PartReportTitle(Function<String, String> messageInKorean, Function<String, String> messageInEnglish) {
        this.messageInKorean = messageInKorean;
        this.messageInEnglish = messageInEnglish;
    }

    public String getMessage(Language language, String value) {
        return (language == Language.KO) ? messageInKorean.apply(value) : messageInEnglish.apply(value);
    }
}
