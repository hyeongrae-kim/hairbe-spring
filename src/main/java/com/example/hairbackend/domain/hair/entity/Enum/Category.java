package com.example.hairbackend.domain.hair.entity.Enum;

public enum Category {
    LENGTH("기장"),
    BANG("앞머리"),
    LAYERED("레이어드"),
    PERM("펌");

    private final String name;

    Category(String name)  {
        this.name = name;
    }

    public String getName(){
        return this.name();
    }
}
