package com.example.hairbackend.application.report;

import com.example.hairbackend.domain.analysisFace.entity.Enum.*;
import com.example.hairbackend.domain.report.entity.EffectOfStyle;
import com.example.hairbackend.domain.user.entity.Language;
import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.Arrays;
import java.util.function.Function;
import java.util.function.Predicate;

public enum ValidFaceFeature {
    ROUND_FACE(value -> value.getFaceShapeType() == FaceShapeType.ROUND, EffectOfStyle::getRoundFaceShape, ValidFaceFeatureMessage.ROUND_FACE),
    OVAL_FACE(value -> value.getFaceShapeType() == FaceShapeType.OVAL, EffectOfStyle::getOvalFaceShape, ValidFaceFeatureMessage.OVAL_FACE),

    // 눈
    LARGE_EYE(value -> value.getFaceEyesSizeType() == FaceEyesSizeType.LARGE_EYE, EffectOfStyle::getFeatureBig, ValidFaceFeatureMessage.LARGE_EYE),
    SMALL_EYE(value -> value.getFaceEyesSizeType() == FaceEyesSizeType.SMALL_EYE, EffectOfStyle::getFeatureSmall, ValidFaceFeatureMessage.SMALL_EYE),
    WELL_PROPORTIONED_EYE(value -> value.getFaceEyesSizeType() == FaceEyesSizeType.WELL_PROPORTIONED, EffectOfStyle::getFeatureNotSmall, ValidFaceFeatureMessage.WELL_PROPORTIONED_EYE),

    // 광대
    SIDE_CHEEK_BONE(value -> value.getFaceShapeType().getCheekbone(), EffectOfStyle::getSideCheekBone, ValidFaceFeatureMessage.SIDE_CHEEK_BONE),

    // 옆 턱
    SIDE_JAW(value -> {
        JawShapeType jawShape = value.getFaceShapeType().getJawShape();
        return jawShape == JawShapeType.DIAMOND || jawShape == JawShapeType.SQUARE;
        }, EffectOfStyle::getSideJaw, ValidFaceFeatureMessage.SIDE_JAW),

    // 얼굴 길이
    SHORT_FACE(value -> value.getFaceLengthType() == FaceLengthType.SHORT, EffectOfStyle::getShortFace, ValidFaceFeatureMessage.SHORT_FACE),
    LONG_FACE(value -> value.getFaceLengthType() == FaceLengthType.LONG, EffectOfStyle::getLongFace, ValidFaceFeatureMessage.LONG_FACE),

    // 상안부, 중안부, 하안부
    LONG_UPPER_FACE(value -> value.getFaceRatioType() == FaceRatioType.LONG_UPPER, EffectOfStyle::getLongUpperFace, ValidFaceFeatureMessage.LONG_UPPER_FACE),
    LONG_MIDDLE_FACE(value -> value.getFaceRatioType() == FaceRatioType.LONG_MIDDLE, EffectOfStyle::getLongMidFace, ValidFaceFeatureMessage.LONG_MIDDLE_FACE),
    LONG_LOWER_FACE(value -> value.getFaceRatioType() == FaceRatioType.LONG_LOWER, EffectOfStyle::getLongLowerFace, ValidFaceFeatureMessage.LONG_LOWER_FACE),
    SHORT_UPPER_FACE(value -> value.getFaceRatioType() == FaceRatioType.SHORT_UPPER, EffectOfStyle::getShortUpperFace, ValidFaceFeatureMessage.SHORT_UPPER_FACE),
    SHORT_MIDDLE_FACE(value -> value.getFaceRatioType() == FaceRatioType.SHORT_MIDDLE, EffectOfStyle::getShortMidFace, ValidFaceFeatureMessage.SHORT_MIDDLE_FACE),
    SHORT_LOWER_FACE(value -> value.getFaceRatioType() == FaceRatioType.SHORT_LOWER, EffectOfStyle::getShortLowerFace, ValidFaceFeatureMessage.SHORT_LOWER_FACE),

    // 인중
    LONG_PHILTRUM(value -> value.getFacePhiltrumType() == FacePhiltrumType.LONG, EffectOfStyle::getIsPhiltrumLong, ValidFaceFeatureMessage.LONG_PHILTRUM),

    //관자놀이
    WIDE_TEMPLE(value -> value.getFaceTempleType() == FaceTempleType.WIDE, EffectOfStyle::getIsTempleWide, ValidFaceFeatureMessage.WIDE_TEMPLE);

    private final Predicate<ProcessedFaceValue> type;
    private final Function<EffectOfStyle, Float> effectValueGetter;
    private final ValidFaceFeatureMessage message;

    ValidFaceFeature(Predicate<ProcessedFaceValue> type, Function<EffectOfStyle, Float> effectValueGetter, ValidFaceFeatureMessage message) {
        this.type = type;
        this.effectValueGetter = effectValueGetter;
        this.message = message;
    }

    public boolean isValidFeature(ProcessedFaceValue processedFaceValue, EffectOfStyle effectValues) {
        return type.test(processedFaceValue) && effectValueGetter.apply(effectValues) != 1.0;
    }

    public Float getEffectScore(ProcessedFaceValue processedFaceValue, EffectOfStyle effectValues) {
        if (type.test(processedFaceValue)){
            return effectValueGetter.apply(effectValues);
        }
        return 1F;
    }



    public String getMessage(Language language){
        return message.getMessage(language);
    }
}
