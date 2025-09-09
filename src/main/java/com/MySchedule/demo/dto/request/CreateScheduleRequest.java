package com.MySchedule.demo.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class CreateScheduleRequest {
    private Integer teacherID;
    private Integer subjectID;
    private Integer classID;
    private Integer timeslotID;
}
