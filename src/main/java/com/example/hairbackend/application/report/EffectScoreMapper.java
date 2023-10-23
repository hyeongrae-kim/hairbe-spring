package com.example.hairbackend.application.report;

import com.example.hairbackend.domain.analysisFace.entity.Enum.*;
import com.example.hairbackend.domain.report.entity.EffectOfStyle;

import java.util.HashMap;
import java.util.Map;

public class EffectScoreMapper {
    private static final Map<FaceShapeType, Float> faceShapeMap = new HashMap<>();
    private static final Map<FaceEyesSizeType, Float> eyesSizeMap = new HashMap<>();
    private static final Map<JawShapeType, Float> jawShapeMap = new HashMap<>();
    private static final Map<FaceLengthType, Float> faceLengthMap = new HashMap<>();
    private static final Map<FaceRatioType, Float> faceRatioMap = new HashMap<>();
    private static final Map<FacePhiltrumType, Float> facePhiltrumMap = new HashMap<>();


    static {
        // 얼굴형 맵 초기화
        faceShapeMap.put(FaceShapeType.ROUND, effectValues.getRoundFaceShape());
        faceShapeMap.put(FaceShapeType.OVAL, effectValues.getOvalFaceShape());

        // 이목구비 크기 맵 초기화
        eyesSizeMap.put(FaceEyesSizeType.LARGE_EYE, effectValues.getFeatureBig());
        eyesSizeMap.put(FaceEyesSizeType.SMALL_EYE, effectValues.getFeatureSmall());
        eyesSizeMap.put(FaceEyesSizeType.WELL_PROPORTIONED, effectValues.getFeatureNotSmall());

        // 턱 모양
        jawShapeMap.put(JawShapeType.DIAMOND, effectValues.getSideJaw());
        jawShapeMap.put(JawShapeType.SQUARE, effectValues.getSideJaw());

        // 얼굴 가로 세로 비율 맵 초기화
        faceLengthMap.put(FaceLengthType.SHORT, effectValues.getShortFace());
        faceLengthMap.put(FaceLengthType.LONG, effectValues.getLongFace());

        // 상중하안부 길이 맵 초기화
        faceRatioMap.put(FaceRatioType.LONG_UPPER, effectValues.getLongUpperFace());
        faceRatioMap.put(FaceRatioType.LONG_MIDDLE, effectValues.getLongMidFace());
        faceRatioMap.put(FaceRatioType.LONG_LOWER, effectValues.getLongLowerFace());
        faceRatioMap.put(FaceRatioType.SHORT_UPPER, effectValues.getShortUpperFace());
        faceRatioMap.put(FaceRatioType.SHORT_MIDDLE, effectValues.getShortMidFace());
        faceRatioMap.put(FaceRatioType.SHORT_LOWER, effectValues.getShortLowerFace());

        // 인중 길이 맵 초기화
        facePhiltrumMap.put(FacePhiltrumType.LONG, effectValues.getIsPhiltrumLong());
        facePhiltrumMap.put(FacePhiltrumType.WELL_PROPORTIONED, effectValues.getIsPhiltrumLong());
    }

    public static Float getEffectValue(FaceShapeType faceShapeType) {
        return faceShapeMap.get(faceShapeType);
    }

    public static Float getEffectValue(FaceEyesSizeType eyesSizeType) {
        return eyesSizeMap.get(eyesSizeType);
    }

    public static Float getEffectValue(JawShapeType jawShapeType) {
        return eyesSizeMap.get(jawShapeType);
    }

    public static Float getEffectValue(FaceLengthType lengthType) {
        return eyesSizeMap.get(lengthType);
    }

    public static Float getEffectValue(FaceRatioType ratioType) {
        return eyesSizeMap.get(ratioType);
    }

    public static Float getEffectValue(FacePhiltrumType philtrumType) {
        return eyesSizeMap.get(philtrumType);
    }
}