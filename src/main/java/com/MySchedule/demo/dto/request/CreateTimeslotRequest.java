package com.MySchedule.demo.dto.request;

import java.time.DayOfWeek;
import com.MySchedule.demo.entity.enums.PeriodNumber;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
public class CreateTimeslotRequest {
    private DayOfWeek dayOfWeek;
    private PeriodNumber periodNumber;
}
