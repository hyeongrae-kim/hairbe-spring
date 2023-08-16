package com.example.hairbackend.infrastructure.editer;

import lombok.Getter;

@Getter
public class AlwaysonScripts {
    public ControlNetScript controlnet;

    public void setControlnet(ControlNetScript controlnet){
        this.controlnet = controlnet;
    }
}
