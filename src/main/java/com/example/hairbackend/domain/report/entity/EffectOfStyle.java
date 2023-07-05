package com.example.hairbackend.domain.report.entity;


import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EffectOfStyle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "description_of_selected_effect_id")
    private Long id;

    private String name;
    private HairStyle hairStyle;

    /**
     * TODO : 1. jpa insert 될 때 default 값을 1로 지정하는 것이 바람직해보인다.
     *      다만 어차피 검사하는 함수 로직에서 null 이면 무시하고 넘어가는 걸로 구현하면 되는 문제이기도 하다.
     *        2. 모든 특징에 대해서 배열을 사용하지 못하고 각각의 값으로 저장해야한다는게 아쉽다.
      */

    // 얼굴형
    private float roundFaceShape;
    private float eggFaceShape;

    // 이목구비 크기
    private float featureSmall;
    private float featureNotSmall;
    private float featureBig;

    // 옆광대
    private float sideCheekBone;
    // 옆턱
    private float sideJaw;
    // 얼굴 가로 대비 세로 비율
    private float longFace;
    private float shortFace;

    // 상중하안부 길이
    private float longUpperFace;
    private float longMidFace;
    private float longLowerFace;
    private float shortUpperFace;
    private float shortMidFace;
    private float shortLowerFace;
    private float appropriateRatio;

    // 인중 긴지
    private float isPhiltrumLong;
    // 관자놀이 여백 긴지
    private float isTempleLong;

}
