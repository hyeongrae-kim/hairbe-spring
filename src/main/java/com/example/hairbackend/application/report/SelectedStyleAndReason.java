package com.example.hairbackend.application.report;

import com.example.hairbackend.application.report.SelectedReason;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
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
