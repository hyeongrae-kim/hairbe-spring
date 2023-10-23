package com.example.hairbackend.application.report;

import com.example.hairbackend.domain.analysisFace.entity.Enum.*;
import com.example.hairbackend.domain.report.entity.EffectOfStyle;
import com.example.hairbackend.domain.user.entity.Language;

import java.util.function.Function;
import java.util.function.Predicate;

public enum ValidFaceFeatureMessage {
    ROUND_FACE("Round face", "둥근형 얼굴"),
    OVAL_FACE("Oval face", "계란형 얼굴"),
    LARGE_EYE("Big eyes", "큰 눈"),
    SMALL_EYE("Simple eyes", "수수한 눈"),
    WELL_PROPORTIONED_EYE("Eyes of appropriate size", "적절한 크기의 눈"),
    SIDE_CHEEK_BONE("Side Cheekbone", "옆 광대"),
    SIDE_JAW("Strong jawline", "옆 턱"),
    SHORT_FACE("Short face", "짧은 얼굴"),
    LONG_FACE("Long face", "긴 얼굴"),
    LONG_UPPER_FACE("Long upper eyelid", "긴 상안부"),
    LONG_MIDDLE_FACE("Long central region", "긴 중안부"),
    LONG_LOWER_FACE("Long lower limb", "긴 하안부"),
    SHORT_UPPER_FACE("Short upper eyelid", "짧은 상안부"),
    SHORT_MIDDLE_FACE("Short central region", "짧은 중안부"),
    SHORT_LOWER_FACE("Short lower limb", "짧은 하안부"),
    LONG_PHILTRUM("Long Philtrum", "긴 인중"),
    WIDE_TEMPLE("Templar margin", "관자놀이 쪽 여백");

    private final String messageInEnglish;
    private final String messageInKorean;

    ValidFaceFeatureMessage(String messageInEnglish, String messageInKorean) {
        this.messageInEnglish = messageInEnglish;
        this.messageInKorean = messageInKorean;
    }

    public String getMessage(Language language) {
        return (language == Language.KO) ? messageInKorean : messageInEnglish;
    }
}
