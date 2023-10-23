package com.example.hairbackend.application.report.dto;

import com.example.hairbackend.application.report.SelectedStyleAndReason;
import lombok.*;

@Getter
@Builder
@AllArgsConstructor
public class StylesToAvoidDto {
    private SelectedStyleAndReason worst;
    private SelectedStyleAndReason secondWorst;
}
