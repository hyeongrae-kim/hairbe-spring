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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "description_of_effect_id")
    private Long id;

    @OneToOne(mappedBy = "descriptionOfEffect")
    private EffectOfStyle effectOfStyle;

    @Column(length = 2000)
    private String subMessageForRecommended;
    @Column(length = 2000)
    private String MessageForRecommended;

    @Column(length = 2000)
    private String subMessageForToAvoid;
    @Column(length = 2000)
    private String MessageForToAvoid;

    private String language;
}
