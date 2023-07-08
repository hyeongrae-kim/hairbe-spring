package com.example.hairbackend.domain.report.dto;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;

public class SelectedStyleAndReason {
    private HairStyle hairStyleCode;
    private String styleName;
    private String effectedBy;
    private String imgUrl;
    private SelectedReason selectedReason;
}
