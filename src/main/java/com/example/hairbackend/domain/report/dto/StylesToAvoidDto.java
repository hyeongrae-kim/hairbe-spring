package com.example.hairbackend.domain.report.dto;

import lombok.*;

@Getter
@Builder
@AllArgsConstructor
public class StylesToAvoidDto {
    private SelectedStyleAndReason worst;
    private SelectedStyleAndReason secondWorst;
}
