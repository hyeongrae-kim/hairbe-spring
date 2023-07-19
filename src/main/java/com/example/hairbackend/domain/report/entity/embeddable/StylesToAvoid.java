package com.example.hairbackend.domain.report.entity.embeddable;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import lombok.*;

import javax.persistence.Embeddable;

@Embeddable
@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class StylesToAvoid {
    private HairStyle worstStyle;
    private String worstWasEffectedBy;

    private HairStyle secondWorstStyle;
    private String secondWorstWasEffectedBy;
}
