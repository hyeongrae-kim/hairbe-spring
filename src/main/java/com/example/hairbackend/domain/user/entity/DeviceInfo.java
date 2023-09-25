package com.example.hairbackend.domain.user.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.Embeddable;

@Embeddable
@Getter
@NoArgsConstructor
public class DeviceInfo {
    String token;
    public static DeviceInfo from(String token){
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.token = token;
        return deviceInfo;
    }
}
