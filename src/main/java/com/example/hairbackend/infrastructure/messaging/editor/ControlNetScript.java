package com.example.hairbackend.infrastructure.messaging.editor;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ControlNetScript {
    @JsonProperty("args")
    public ControlNetArgs[] args;

    public void setControlNetArg(ControlNetArgs[] arg){
        this.args = arg;
    }
}
