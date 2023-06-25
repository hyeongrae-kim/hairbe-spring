package com.example.hairbackend.presentation.user;

import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.service.UserService;
import com.example.hairbackend.presentation.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RequestMapping("/user")
@RestController
public class UserController {
    private final UserService userService;

    @PostMapping("/register/anonymous")
    public ApiResponse registerAnonymous() {
        return ApiResponse.success(userService.register(User.anonymousUser()));
    }

    @GetMapping("/{name}/exists")
    public ApiResponse existCheckName(@PathVariable String name) {
        return ApiResponse.success(userService.existsUserByName(name));
    }

}
