package com.MySchedule.demo.service.schedule.impl;

import com.MySchedule.demo.dto.request.CreateScheduleRequest;
import com.MySchedule.demo.dto.request.schedule.RegisterClassRequest;
import com.MySchedule.demo.dto.response.schedule.RegisterClassResponse;
import com.MySchedule.demo.entity.*;
import com.MySchedule.demo.exception.NotFoundException;
import com.MySchedule.demo.repository.ScheduleRepository;
import com.MySchedule.demo.service.schedule.ScheduleService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@AllArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {
    private final ScheduleRepository scheduleRepository;
    @Override
    public void createSchedule(CreateScheduleRequest request) {
        Integer teacherID = request.getTeacherID();
        Integer subjectID = request.getSubjectID();
        Integer classID = request.getClassID();
        Integer timeslotID = request.getTimeslotID();

        User user = new User();
        user.setId(teacherID);

        Subject subject = new Subject();
        subject.setId(subjectID);

        ClassEntity classEntity = new ClassEntity();
        classEntity.setId(classID);

        Timeslot timeslot = new Timeslot();
        timeslot.setId(timeslotID);

        Schedule schedule = new Schedule();
        schedule.setUser(user);
        schedule.setSubject(subject);
        schedule.setClassEntity(classEntity);
        schedule.setTimeSlot(timeslot);

        scheduleRepository.save(schedule);

    }

    @Override
    public void deleteSchedule(Integer scheduleID) {
        // Implementation for clearing schedule
        scheduleRepository.deleteById(scheduleID);
    }

    @Override
    @Transactional
    public RegisterClassResponse registerClass(RegisterClassRequest request) {
        // Implementation for registering a class to a timeslot
        Integer classID = request.getClassID();
        Integer timeslotID = request.getTimeslotID();
        String alias = request.getAlias();
        Integer userID = request.getUserID();

        Schedule existingSchedule = scheduleRepository.findByTeacherIdAndClassId(userID, classID)
                .orElseThrow(()-> new NotFoundException("Đã đăng kí đủ số tiết"));
        Timeslot timeslot = new Timeslot();
        timeslot.setId(timeslotID);
        existingSchedule.setTimeSlot(timeslot);
        scheduleRepository.save(existingSchedule);


        return new RegisterClassResponse(alias, classID, timeslotID);
    }

    @Override
    public List<Schedule> getScheduleByClassId(Integer classID) {
        List<Schedule> schedules = scheduleRepository.findByClassId(classID);
        if (!schedules.isEmpty()) {
            throw new NotFoundException("Không tìm thấy lịch học cho lớp với ID: " + classID);
        }
        return schedules;
    }
}
