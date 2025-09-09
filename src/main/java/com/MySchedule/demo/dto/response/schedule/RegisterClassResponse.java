package com.MySchedule.demo.dto.response.schedule;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RegisterClassResponse {
    private String alias;
    private Integer classID;
    private Integer timeslotID;
}
