package com.example.hairbackend.presentation.editor.request;

import com.example.hairbackend.domain.editor.Gender;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

@Getter
@NoArgsConstructor
public class HairEditorBaldRequest {
    @Pattern(regexp = "^[^.]*$", message = "이미지명에 .은 포함될 수 없습니다.")
    @NotBlank(message = "이미지명은 필수 값입니다.")
    String imgName;
    @NotBlank(message = "사용자명은 필수 값입니다.")
    String userName;
    @NotBlank(message = "토큰은 필수 값입니다.")
    String token;
    @NotNull(message = "성별은 필수 값입니다.")
    Gender gender;
}
