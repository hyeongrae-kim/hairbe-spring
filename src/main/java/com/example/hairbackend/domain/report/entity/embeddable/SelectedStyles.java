package com.example.hairbackend.domain.report.entity.embeddable;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import lombok.*;

import javax.persistence.Embeddable;
import javax.persistence.Embedded;
import java.util.*;

@Embeddable
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SelectedStyles {
    @Embedded
    private RecommendedStyles recommendedStyles;
    @Embedded
    private StylesToAvoid stylesToAvoid;

    public List<HairStyle> toHairStyleList(){
        return Arrays.asList(
                recommendedStyles.getLength(),
                recommendedStyles.getBang(),
                recommendedStyles.getLayered(),
                recommendedStyles.getPerm(),
                stylesToAvoid.getWorstStyle(),
                stylesToAvoid.getSecondWorstStyle()
        );
    }

    public String getEffectedBy(HairStyle hairStyle) {
        Map<HairStyle, String> effectedByMap = new HashMap<>();
        effectedByMap.put(recommendedStyles.getLength(), recommendedStyles.getLengthWasEffectedBy());
        effectedByMap.put(recommendedStyles.getBang(), recommendedStyles.getBangWasEffectedBy());
        effectedByMap.put(recommendedStyles.getLayered(), recommendedStyles.getLayeredWasEffectedBy());
        effectedByMap.put(recommendedStyles.getPerm(), recommendedStyles.getPermWasEffectedBy());
        effectedByMap.put(stylesToAvoid.getWorstStyle(), stylesToAvoid.getWorstWasEffectedBy());

        return effectedByMap.getOrDefault(hairStyle, stylesToAvoid.getSecondWorstWasEffectedBy());
    }
}
