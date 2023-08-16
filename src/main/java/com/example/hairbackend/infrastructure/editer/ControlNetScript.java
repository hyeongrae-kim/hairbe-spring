package com.example.hairbackend.infrastructure.editer;

import lombok.Getter;

@Getter
public class ControlNetScript {
    public ControlNetArgs[] args;

    public void setControlNetArg(ControlNetArgs[] arg){
        this.args = arg;
    }
}
