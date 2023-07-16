package com.example.hairbackend.application.report.dto;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class SelectedStylesDepre {

    private List<HairStyle> recommended;
    private List<HairStyle> worst;
}
