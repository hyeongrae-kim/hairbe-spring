package com.example.hairbackend.domain.report.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@NoArgsConstructor
public class SelectedReason {
    private String writtenAbout;
    private SelectedReasonBody reason;
    private SelectedReasonBody perferredStyling;
    private List<String> imgUrls;
}
