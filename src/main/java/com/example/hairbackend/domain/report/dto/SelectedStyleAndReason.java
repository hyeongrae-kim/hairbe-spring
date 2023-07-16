package com.example.hairbackend.domain.report.dto;

import com.example.hairbackend.domain.hair.entity.Enum.Category;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import com.example.hairbackend.domain.report.entity.FaceAnalysisReport;
import lombok.*;

@Getter
@Builder
@AllArgsConstructor
public class SelectedStyleAndReason {
    private HairStyle hairStyleCode;
    private String styleName;
    private String effectedBy;
    private String imgUrl;
    private SelectedReason selectedReason;
}
