package com.example.hairbackend.presentation.user;

import com.example.hairbackend.domain.user.entity.User;
import com.example.hairbackend.domain.user.service.UserService;
import com.example.hairbackend.presentation.common.ApiResponse;
import com.example.hairbackend.presentation.user.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RequestMapping("/user")
@RestController
public class UserController {
    private final UserService userService;

    @PostMapping("/create/anonymous")
    public ApiResponse<String> createAnonymous() {
        User user = userService.create(User.anonymousUser());
        return ApiResponse.success(user.getName());
    }

    @GetMapping("/{name}/exists")
    public ApiResponse<Boolean> existCheckName(@PathVariable String name) {
        return ApiResponse.success(userService.existsUserByName(name));
    }

    @GetMapping("/collect")
    public ApiResponse updatePhoneNumber(@RequestParam(value = "phoneNumber") String phoneNumber) {
//        return ApiResponse.success(userService.existsUserByName(phoneNumber));
        return ApiResponse.success(null);
    }

}
