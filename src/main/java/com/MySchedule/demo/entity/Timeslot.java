package com.MySchedule.demo.entity;

import com.MySchedule.demo.entity.enums.PeriodNumber;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.DayOfWeek;


@Entity
@Table(name = "timeslots")
@Getter
@Setter
@NoArgsConstructor
public class Timeslot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    private DayOfWeek dayOfWeek;

    @Enumerated(EnumType.ORDINAL)
    private PeriodNumber periodNumber;
}
