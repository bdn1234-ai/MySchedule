package com.MySchedule.demo.controller.admin;

import com.MySchedule.demo.dto.request.CreateScheduleRequest;
import com.MySchedule.demo.dto.response.BaseResponse;
import com.MySchedule.demo.entity.Schedule;
import com.MySchedule.demo.entity.security.CustomUserDetails;
import com.MySchedule.demo.service.schedule.ScheduleService;
import com.MySchedule.demo.service.user.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/schedules")
@AllArgsConstructor
public class ScheduleController {
    private final ScheduleService scheduleService;
    private final UserService userService;

    @GetMapping("/{teacherID}")
    public BaseResponse<List<Schedule>> getUserSchedule(@AuthenticationPrincipal CustomUserDetails currentUser, @PathVariable Integer teacherID) {
        return BaseResponse.ok(userService.getUserSchedule(teacherID));
    }

    @PostMapping()
    public void createSchedule(@AuthenticationPrincipal CustomUserDetails currentUser, CreateScheduleRequest request) {
        scheduleService.createSchedule(request);
    }


    @DeleteMapping
    public void deleteSchedule(@AuthenticationPrincipal CustomUserDetails currentUser, Integer scheduleID) {
        scheduleService.deleteSchedule(scheduleID);
    }


}
