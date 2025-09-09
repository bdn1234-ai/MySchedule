package com.MySchedule.demo.controller.admin;

import com.MySchedule.demo.dto.response.BaseResponse;
import com.MySchedule.demo.entity.ClassEntity;
import com.MySchedule.demo.entity.security.CustomUserDetails;
import com.MySchedule.demo.service.Class.ClassService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/classes")
@AllArgsConstructor
public class ClassController {
    private final ClassService classService;

    @GetMapping
    public BaseResponse<List<ClassEntity>> getAllClasses(@AuthenticationPrincipal CustomUserDetails currentUser) {
        return BaseResponse.ok(classService.getAllClasses());
    }

    @PostMapping
    public void createClass(@AuthenticationPrincipal CustomUserDetails currentUser, String className) {
        classService.createClass(className);
    }

    @DeleteMapping
    public void deleteClass(@AuthenticationPrincipal CustomUserDetails currentUser, Integer classID) {
        classService.deleteClass(classID);
    }
}
