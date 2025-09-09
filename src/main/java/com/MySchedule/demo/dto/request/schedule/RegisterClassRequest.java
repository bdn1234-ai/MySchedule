package com.MySchedule.demo.dto.request.schedule;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterClassRequest {
    private Integer userID;
    private String alias;
    private Integer classID;
    private Integer timeslotID;
}
