package com.MySchedule.demo.service.subject;

import com.MySchedule.demo.entity.Subject;

import java.util.List;

public interface SubjectService {
    List<Subject> getAllSubjects();
    void createSubject(String subjectName);
    void deleteSubject(Integer subjectID);
}
