package com.example.hairbackend.presentation.face.request;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
@Getter
@Data
@NoArgsConstructor
public class UserFaceFeatureRequest {
    private String name;
    private String cheekbone;
    private String jawShape;
}
