package com.MySchedule.demo.service.Class;

import com.MySchedule.demo.entity.ClassEntity;

import java.util.List;

public interface ClassService {
    List<ClassEntity> getAllClasses();
    void createClass(String className);
    void deleteClass(Integer classID);
}
