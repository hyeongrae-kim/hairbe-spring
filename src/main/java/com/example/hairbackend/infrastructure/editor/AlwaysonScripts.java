package com.example.hairbackend.infrastructure.editor;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AlwaysonScripts {
    @JsonProperty("controlnet")
    private ControlNetScript controlnet;

    public void setControlnet(ControlNetScript controlnet){
        this.controlnet = controlnet;
    }
}
