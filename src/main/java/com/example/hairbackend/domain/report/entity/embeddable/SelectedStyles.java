package com.example.hairbackend.domain.report.entity.embeddable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import javax.persistence.Embeddable;
import javax.persistence.Embedded;

@Embeddable
@Getter
@Builder
@AllArgsConstructor
public class SelectedStyles {
    @Embedded
    private RecommendedStyles recommendedStyles;
    @Embedded
    private StylesToAvoid stylesToAvoid;
}
