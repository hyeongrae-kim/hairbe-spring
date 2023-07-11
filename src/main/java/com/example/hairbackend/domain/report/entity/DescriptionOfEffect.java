package com.example.hairbackend.domain.report.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DescriptionOfEffect {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "description_of_effect_id")
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "effect_of_style_id")
    private EffectOfStyle effectOfStyle;

    private String subMessageForRecommended;
    private String MessageForRecommended;

    private String subMessageForToAvoid;
    private String MessageForToAvoid;
}
