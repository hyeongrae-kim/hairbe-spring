package com.example.hairbackend.presentation.editor.request;

import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

@Getter
@NoArgsConstructor
public class HairEditToolBaldRequest {
    @Pattern(regexp = "^[^.]*$", message = "이미지명에 .은 포함될 수 없습니다.")
    @NotBlank(message = "이미지명은 필수 값입니다.")
    String imgName;
}
