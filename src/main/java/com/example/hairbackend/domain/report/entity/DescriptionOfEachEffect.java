package com.example.hairbackend.domain.report.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)

// 효과랑 1대 1 대응하는 효과에 대한 설명
public class DescriptionOfEachEffect {

    //EffectOfStyle 과 OneToOne Mapping 이기 때문에 EffectOfStyle 의 PK를 PK로 갖는다. (FK -> PK)
    @Id
    @Column(name = "description_of_each_effect_id")
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "description_of_each_effect_id", referencedColumnName = "effect_of_style_id")
    private EffectOfStyle effectOfStyle;

    private Boolean isRecommended;
    private String subMessage;
    private String message;

}
