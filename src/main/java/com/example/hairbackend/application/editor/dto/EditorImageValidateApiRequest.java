package com.example.hairbackend.application.editor.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class EditorImageValidateApiRequest {
    private String status;
    private String error;
}
