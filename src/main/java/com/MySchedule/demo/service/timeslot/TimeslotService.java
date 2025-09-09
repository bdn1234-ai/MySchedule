package com.MySchedule.demo.service.timeslot;

import com.MySchedule.demo.dto.request.CreateTimeslotRequest;
import com.MySchedule.demo.entity.Timeslot;

import java.util.List;

public interface TimeslotService {
    List<Timeslot> getAllTimeslots();
    void createTimeslot(CreateTimeslotRequest request);
    void deleteTimeslot(Integer timeslotID);
}
