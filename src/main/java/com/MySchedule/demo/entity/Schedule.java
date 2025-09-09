package com.MySchedule.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "schedules",
        uniqueConstraints = {
            @UniqueConstraint(columnNames = {"class_id", "timeslot_id"}),
            @UniqueConstraint(columnNames = {"user_id", "timeslot_id"})
    })
@Getter
@Setter
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;



    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @ManyToOne
    @JoinColumn(name = "class_id", nullable = false)
    private ClassEntity classEntity;

    // FK tới TimeSlot
    @ManyToOne
    private Timeslot timeSlot;


}
