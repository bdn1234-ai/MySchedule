package com.MySchedule.demo.service.user.impl;

import com.MySchedule.demo.dto.response.user.UserClassResponse;
import com.MySchedule.demo.entity.ClassEntity;
import com.MySchedule.demo.entity.Schedule;
import com.MySchedule.demo.entity.User;
import com.MySchedule.demo.entity.enums.Role;
import com.MySchedule.demo.exception.NotFoundException;
import com.MySchedule.demo.repository.ScheduleRepository;
import com.MySchedule.demo.repository.UserRepository;
import com.MySchedule.demo.service.user.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private final ScheduleRepository scheduleRepository;
    private final UserRepository userRepository;

    @Override
    public List<ClassEntity> getUserClass(Integer userID) {
        var schedules = scheduleRepository.findClassesByTeacherId(userID);
        if (schedules.isEmpty()) {
            throw new NotFoundException("Giáo viên không có lớp nào");
        }
        return schedules;
    }

    @Override
    public List<User> getAllTeachers() {
        Role role = Role.USER;
        return userRepository.findAllByRole(role);
    }

    @Override
    public List<Schedule> getUserSchedule(Integer userID) {
        var schedules = scheduleRepository.findByTeacherId(userID);
        if (schedules.isEmpty()) {
            throw new NotFoundException("Giáo viên không có lịch nào");
        }
        return schedules;
    }

    @Override
    public void deleteUser(Integer userID) {
        var user = userRepository.findById(userID)
                .orElseThrow(() -> new NotFoundException("Người dùng không tồn tại"));
        userRepository.delete(user);
    }
}
