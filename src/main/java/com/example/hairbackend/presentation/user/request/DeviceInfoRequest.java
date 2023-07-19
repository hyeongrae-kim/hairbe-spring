package com.example.hairbackend.presentation.user.request;

import com.example.hairbackend.domain.user.entity.DeviceInfo;
import com.example.hairbackend.domain.user.entity.PrivacyPolicyAgreement;
import lombok.*;

import javax.validation.constraints.NotNull;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class DeviceInfoRequest {
    @NotNull(message = "잘못된 접근입니다.")
    String registrationToken;

    public DeviceInfo toEntity(){
        return DeviceInfo.from(registrationToken);
    }
}
