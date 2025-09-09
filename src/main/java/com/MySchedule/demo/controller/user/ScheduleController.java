package com.MySchedule.demo.controller.user;

import com.MySchedule.demo.dto.response.BaseResponse;
import com.MySchedule.demo.entity.Schedule;
import com.MySchedule.demo.entity.security.CustomUserDetails;
import com.MySchedule.demo.service.schedule.ScheduleService;
import com.MySchedule.demo.service.user.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user/schedules")
@AllArgsConstructor
public class ScheduleController {
    private final ScheduleService scheduleService;
    private final UserService userService;

    @GetMapping()
    public BaseResponse<List<Schedule>> getUserSchedule(@AuthenticationPrincipal CustomUserDetails currentUser) {
        return BaseResponse.ok(userService.getUserSchedule(currentUser.getId()));
    }

    @GetMapping("/{classID}")
    public BaseResponse<List<Schedule>> getClassSchedule(@AuthenticationPrincipal CustomUserDetails currentUser, @PathVariable Integer classID){
        return BaseResponse.ok(scheduleService.getScheduleByClassId(classID));
    }

}
