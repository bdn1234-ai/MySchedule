package com.MySchedule.demo.controller.admin;

import com.MySchedule.demo.dto.request.CreateTimeslotRequest;
import com.MySchedule.demo.dto.response.BaseResponse;
import com.MySchedule.demo.entity.Timeslot;
import com.MySchedule.demo.entity.security.CustomUserDetails;
import com.MySchedule.demo.service.timeslot.TimeslotService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/timeslots")
@AllArgsConstructor
public class TimeslotController {
    private final TimeslotService timeslotService;
    @GetMapping
    public BaseResponse<List<Timeslot>> getAllTimeslots(@AuthenticationPrincipal CustomUserDetails currentUser) {
        return BaseResponse.ok(timeslotService.getAllTimeslots());
    }

    @PostMapping
    public void createTimeslot(@AuthenticationPrincipal CustomUserDetails currentUser, CreateTimeslotRequest request) {
        timeslotService.createTimeslot(request);
    }

    @DeleteMapping
    public void deleteTimeslot(@AuthenticationPrincipal CustomUserDetails currentUser, Integer timeslotID) {
        timeslotService.deleteTimeslot(timeslotID);
    }


}
