package com.example.hairbackend.infrastructure.editor;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ControlNetScript {
    @JsonProperty("args")
    private ControlNetArgs[] args;

    public void setControlNetArg(ControlNetArgs[] arg){
        this.args = arg;
    }

    public void addControlNetArg(ControlNetArgs arg){
        if (args == null) {
            setControlNetArg(new ControlNetArgs[]{arg});
        } else {
            List<ControlNetArgs> argList = new ArrayList<>(Arrays.asList(args));
            argList.add(arg);
            args = argList.toArray(new ControlNetArgs[0]);
        }
    }
}
