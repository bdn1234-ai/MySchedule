package com.MySchedule.demo.dto.request.auth;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LogoutRequest {

    // Có thể sử dụng để đăng xuất ở tất cả thiết bị hoặc chỉ thiết bị hiện tại
    private boolean logoutFromAllDevices = false;

    // Refresh token hiện tại để vô hiệu hoá (nếu chỉ muốn đăng xuất khỏi thiết bị hiện tại)
    @NotBlank
    private String refreshToken;
}
