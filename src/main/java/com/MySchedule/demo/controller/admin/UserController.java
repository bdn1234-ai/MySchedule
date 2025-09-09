package com.MySchedule.demo.controller.admin;

import com.MySchedule.demo.dto.request.auth.RegisterRequest;
import com.MySchedule.demo.dto.response.BaseResponse;
import com.MySchedule.demo.entity.User;
import com.MySchedule.demo.entity.security.CustomUserDetails;
import com.MySchedule.demo.service.auth.AuthService;
import com.MySchedule.demo.service.user.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/users")
@AllArgsConstructor
public class UserController {
    private final UserService userService;
    private final AuthService authService;

    @GetMapping()
    public BaseResponse<List<User>> getAllTeachers(@AuthenticationPrincipal CustomUserDetails currentUser) {
        return BaseResponse.ok(userService.getAllTeachers());
    }

    @PostMapping
    public void createUser(@AuthenticationPrincipal CustomUserDetails currentUser, RegisterRequest request) {
        authService.register(request);
    }

    @DeleteMapping
    public void deleteUser(@AuthenticationPrincipal CustomUserDetails currentUser, Integer userID) {
        userService.deleteUser(userID);
    }
}
