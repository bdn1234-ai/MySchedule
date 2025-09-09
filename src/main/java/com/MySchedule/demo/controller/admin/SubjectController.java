package com.MySchedule.demo.controller.admin;

import com.MySchedule.demo.dto.response.BaseResponse;
import com.MySchedule.demo.entity.Subject;
import com.MySchedule.demo.entity.security.CustomUserDetails;
import com.MySchedule.demo.service.subject.SubjectService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/subjects")
@AllArgsConstructor
public class SubjectController {
    private final SubjectService subjectService;

    @GetMapping
    public BaseResponse<List<Subject>> getAllSubjects(@AuthenticationPrincipal CustomUserDetails currentUser) {
        return BaseResponse.ok(subjectService.getAllSubjects());
    }

    @PostMapping
    public void createSubject(@AuthenticationPrincipal CustomUserDetails currentUser, String subjectName) {
        subjectService.createSubject(subjectName);
    }

    @DeleteMapping
    public void deleteSubject(@AuthenticationPrincipal CustomUserDetails currentUser, Integer subjectID) {
        subjectService.deleteSubject(subjectID);
    }
}
