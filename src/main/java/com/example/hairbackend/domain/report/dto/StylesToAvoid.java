package com.example.hairbackend.domain.report.dto;

import lombok.*;

@Getter
@Builder
@AllArgsConstructor
public class StylesToAvoid {
    private SelectedStyleAndReason worst;
    private SelectedStyleAndReason secondWorst;
}
