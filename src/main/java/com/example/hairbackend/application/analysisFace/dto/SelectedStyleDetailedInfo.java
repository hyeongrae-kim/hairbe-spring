package com.example.hairbackend.application.analysisFace.dto;

import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.application.report.dto.ProcessedFaceValue;

import java.util.List;

public class SelectedStyleDetailedInfo {
    private HairStyle selectedStyle;
    List<Long> validEffectIds;
    ProcessedFaceValue effectedFaceElements;
}
