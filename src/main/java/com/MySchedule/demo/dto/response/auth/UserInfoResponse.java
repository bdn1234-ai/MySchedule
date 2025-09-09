package com.MySchedule.demo.dto.response.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserInfoResponse {
    private Integer id;
    private String email;
    private String name;
    private List<String> roles;
    // Thêm các thông tin cần thiết về người dùng tùy theo yêu cầu của hệ thống
}
