package com.MySchedule.demo.controller.user;

import com.MySchedule.demo.dto.request.schedule.RegisterClassRequest;
import com.MySchedule.demo.dto.response.schedule.RegisterClassResponse;
import com.MySchedule.demo.service.schedule.ScheduleService;
import lombok.AllArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.messaging.simp.SimpMessagingTemplate;

@Controller
@AllArgsConstructor
public class ScheduleWebSocketController {
    private final ScheduleService scheduleService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/registerClass")
    @SendTo("/topic/classUpdates")
    public void registerClass(RegisterClassRequest request) {
        RegisterClassResponse response = scheduleService.registerClass(request);
        messagingTemplate.convertAndSend("/topic/class/" + response.getClassID(), response);
    }
}
