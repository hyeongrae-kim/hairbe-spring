package com.example.hairbackend.presentation.user.response;

import com.example.hairbackend.domain.user.entity.User;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
public class UserResponse {
    private Long id;
    private String username;

    public static UserResponse fromEntity(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getName())
                .build();
    }

}
