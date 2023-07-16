package com.example.hairbackend.domain.report.entity;


import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.hair.entity.Enum.SentimentType;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.NotNull;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EffectOfStyle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "effect_of_style_id")
    private Long id;

    private String effectDetail;
    @NotNull
    @Enumerated(EnumType.STRING)
    private HairStyle hairStyle;
    @Enumerated(EnumType.STRING)
    private HairStyle validOnSpecificLength; // 특정 기장에 대해서만 유효해지는 효과를 구분하기 위함
    @Enumerated(EnumType.STRING)
    private SentimentType sentimentType;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "description_of_effect_id")
    private DescriptionOfEffect descriptionOfEffect;

    /**
     * TODO : 1. jpa insert 될 때 default 값을 1로 지정하는 것이 바람직해보인다.
     *      다만 어차피 검사하는 함수 로직에서 null 이면 무시하고 넘어가는 걸로 구현하면 되는 문제이기도 하다.
     *        2. 모든 특징에 대해서 배열을 사용하지 못하고 각각의 값으로 저장해야한다는게 아쉽다.
      */

    // 얼굴형
    private Float roundFaceShape;
    private Float ovalFaceShape;

    // 이목구비 크기
    private Float featureSmall;
    private Float featureNotSmall;
    private Float featureBig;

    // 옆광대
    private Float sideCheekBone;
    // 옆턱
    private Float sideJaw;
    // 얼굴 가로 대비 세로 비율
    private Float longFace;
    private Float shortFace;

    // 상중하안부 길이
    private Float longUpperFace;
    private Float longMidFace;
    private Float longLowerFace;
    private Float shortUpperFace;
    private Float shortMidFace;
    private Float shortLowerFace;
    private Float appropriateRatio;

    // 인중 긴지
    private Float isPhiltrumLong;
    // 관자놀이 여백 긴지
    private Float isTempleWide;
}
