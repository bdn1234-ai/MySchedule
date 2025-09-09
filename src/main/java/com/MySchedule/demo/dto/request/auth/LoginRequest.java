package com.MySchedule.demo.dto.request.auth;



import jakarta.persistence.Column;
import jakarta.validation.Valid;
import lombok.Data;

@Data
@Valid
public class LoginRequest {
    @Column(length = 255, unique = true, nullable = false)
    private String username;

    @Column(length = 255, nullable = false)
    private String password;
}

