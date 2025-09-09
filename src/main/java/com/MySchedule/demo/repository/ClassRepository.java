package com.MySchedule.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.MySchedule.demo.entity.ClassEntity;


public interface ClassRepository extends JpaRepository<ClassEntity, Integer> {
}
