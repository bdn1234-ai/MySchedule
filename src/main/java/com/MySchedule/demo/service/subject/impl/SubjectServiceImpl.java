package com.MySchedule.demo.service.subject.impl;

import com.MySchedule.demo.entity.Subject;
import com.MySchedule.demo.repository.SubjectRepository;
import com.MySchedule.demo.service.subject.SubjectService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository subjectRepository;

    @Override
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    @Override
    public void createSubject(String subjectName) {
        Subject subject = new Subject();
        subject.setSubjectName(subjectName);
        subjectRepository.save(subject);
    }

    @Override
    public void deleteSubject(Integer subjectID) {
        subjectRepository.deleteById(subjectID);
    }
}
