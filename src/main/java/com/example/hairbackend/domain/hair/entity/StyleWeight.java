package com.example.hairbackend.domain.hair.entity;

import com.example.hairbackend.domain.hair.entity.Enum.SentimentType;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
public class StyleWeight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "style_weight_id")
    private Long id;
    private SentimentType sentimentType;
    @Embedded
    private FeatureWeight featureWeight;

    private String title;
    private String description;
}
