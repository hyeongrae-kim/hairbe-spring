package com.example.hairbackend.application.report.dto;

import com.example.hairbackend.domain.hair.entity.Enum.Category;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Comparator;
import java.util.List;

@Getter
@AllArgsConstructor
public class HairStyleScore {
    private HairStyle hairStyle;
    private Float score;

    public static HairStyle getBestStyleInCategory(Category category, List<HairStyleScore> scores) {
        return scores.stream()
                .filter(score -> score.getHairStyle().getCategory().equals(category))
                .max(Comparator.comparing(HairStyleScore::getScore))
                .map(HairStyleScore::getHairStyle)
                .orElse(null);
    }
}
