package com.MySchedule.demo.service.Class.impl;

import com.MySchedule.demo.entity.ClassEntity;
import com.MySchedule.demo.service.Class.ClassService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import com.MySchedule.demo.repository.ClassRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ClassServiceImpl implements ClassService {
    private final ClassRepository classRepository;

    @Override
    public List<ClassEntity> getAllClasses() {
        return classRepository.findAll();
    }

    @Override
    public void createClass(String className) {
        ClassEntity newClass = new ClassEntity();
        newClass.setClassName(className);
        classRepository.save(newClass);
    }
    @Override
    public void deleteClass(Integer classID) {
        classRepository.deleteById(classID);
    }


}
