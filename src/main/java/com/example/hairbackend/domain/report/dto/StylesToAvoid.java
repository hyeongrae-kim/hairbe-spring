package com.example.hairbackend.domain.report.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class StylesToAvoid {
    private SelectedStyleAndReason worst;
    private SelectedStyleAndReason secondWorst;
}
