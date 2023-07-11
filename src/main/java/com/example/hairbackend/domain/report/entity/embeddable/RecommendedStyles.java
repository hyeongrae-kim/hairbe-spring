package com.example.hairbackend.domain.report.entity.embeddable;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import lombok.*;

import javax.persistence.Embeddable;

@Embeddable
@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RecommendedStyles {

    private HairStyle recommendedLength;
    private String lengthWasEffectedBy;

    private HairStyle recommendedBang;
    private String bangWasEffectedBy;

    private HairStyle recommendedLayered;
    private String layeredWasEffectedBy;

    private HairStyle recommendedPerm;
    private String permWasEffectedBy;
}
