package com.MySchedule.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.MySchedule.demo.entity.Timeslot;

public interface TimeslotRepository extends JpaRepository<Timeslot, Integer> {
}
