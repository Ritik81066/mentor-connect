package com.example.mentor_connect.controller;

import com.example.mentor_connect.service.SessionService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @PostMapping("/schedule")
    public String scheduleSession() {
        sessionService.scheduleSession();
        return "Session scheduled successfully";
    }
}