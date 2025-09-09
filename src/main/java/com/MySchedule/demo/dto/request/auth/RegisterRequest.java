package com.MySchedule.demo.dto.request.auth;

import com.MySchedule.demo.annotation.UniqueEmail;
import com.MySchedule.demo.annotation.UniqueUsername;
import com.MySchedule.demo.entity.enums.Role;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
@Valid
public class RegisterRequest {
    @NotBlank(message = "Tên không được để trống")
    @Size(max = 255, message = "Tên không được quá 255 ký tự")
    private String name;

    @NotBlank(message = "Tên đăng nhập không được để trống")
    @Size(max = 255, message = "Tên đăng nhập không được quá 255 ký tự")
    @UniqueUsername()
    private String username; // Sẽ kiểm tra tính duy nhất thủ công

    @NotBlank(message = "Mật khẩu không được để trống")
    @Size(min = 6, max = 255, message = "Mật khẩu phải từ 6 đến 255 ký tự")
    private String password;

    private Role role;

    private String alias;
    @NotBlank(message = "Email không được để trống")
    @Size(max = 255, message = "Email không được quá 255 ký tự")
    @UniqueEmail()
    private String email;
    private String phone;
}
