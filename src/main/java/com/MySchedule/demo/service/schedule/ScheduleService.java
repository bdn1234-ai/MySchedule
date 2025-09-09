package com.MySchedule.demo.service.schedule;

import com.MySchedule.demo.dto.request.CreateScheduleRequest;
import com.MySchedule.demo.dto.request.schedule.RegisterClassRequest;
import com.MySchedule.demo.dto.response.schedule.RegisterClassResponse;
import com.MySchedule.demo.entity.Schedule;

import java.util.List;

public interface ScheduleService {
    void createSchedule(CreateScheduleRequest request);
    void deleteSchedule(Integer userID);

    RegisterClassResponse registerClass(RegisterClassRequest request);
    List<Schedule> getScheduleByClassId(Integer classID);
}
