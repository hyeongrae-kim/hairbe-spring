package com.example.hairbackend.domain.report.dto;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class SelectedStyleAndReason {
    private HairStyle hairStyleCode;
    private String styleName;
    private String effectedBy;
    private String imgUrl;
    private SelectedReason selectedReason;
}
