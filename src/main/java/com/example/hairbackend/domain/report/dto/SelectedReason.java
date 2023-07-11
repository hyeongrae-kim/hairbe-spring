package com.example.hairbackend.domain.report.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@Getter
public class SelectedReason {
    private String writtenAbout;
    private SelectedReasonBody reason;
    private SelectedReasonBody preferredStyling;
    private List<String> imgUrls;

    @Builder
    SelectedReason(String writtenAbout, SelectedReasonBody reason, SelectedReasonBody preferredStyling, List<String> imgUrls){
        this.writtenAbout = writtenAbout;
        this.reason = reason;
        this.preferredStyling= preferredStyling;
        this.imgUrls = imgUrls;
    }

}
