package com.MySchedule.demo.service.user;

import com.MySchedule.demo.entity.ClassEntity;
import com.MySchedule.demo.entity.Schedule;
import com.MySchedule.demo.entity.User;

import java.util.List;

public interface UserService {
    List<ClassEntity> getUserClass(Integer userID);
    List<Schedule> getUserSchedule(Integer userID);
    List<User> getAllTeachers();
    void deleteUser(Integer userID);
}
