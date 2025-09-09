package com.MySchedule.demo.service.timeslot.impl;

import com.MySchedule.demo.dto.request.CreateTimeslotRequest;
import com.MySchedule.demo.entity.Timeslot;
import com.MySchedule.demo.repository.TimeslotRepository;
import com.MySchedule.demo.service.timeslot.TimeslotService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class TimeslotServiceImpl implements TimeslotService {
    private final TimeslotRepository timeslotRepository;

    @Override
    public java.util.List<Timeslot> getAllTimeslots() {
        return timeslotRepository.findAll();
    }

    @Override
    public void createTimeslot(CreateTimeslotRequest request) {
        Timeslot timeslot = new Timeslot();
        timeslot.setDayOfWeek(request.getDayOfWeek());
        timeslot.setPeriodNumber(request.getPeriodNumber());
        timeslotRepository.save(timeslot);
    }

    @Override
    public void deleteTimeslot(Integer timeslotID) {
        timeslotRepository.deleteById(timeslotID);
    }
}
