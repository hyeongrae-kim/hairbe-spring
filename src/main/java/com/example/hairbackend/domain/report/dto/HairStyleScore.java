package com.example.hairbackend.domain.report.dto;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class HairStyleScore {
    private HairStyle hairStyle;
    private Float score;
}
