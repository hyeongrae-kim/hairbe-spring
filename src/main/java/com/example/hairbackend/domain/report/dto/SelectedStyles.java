package com.example.hairbackend.domain.report.dto;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
public class SelectedStyles {

    private List<HairStyle> recommended;
    private List<HairStyle> worst;
}
