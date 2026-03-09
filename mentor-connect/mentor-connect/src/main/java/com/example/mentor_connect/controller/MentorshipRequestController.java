package com.example.mentor_connect.controller;

import com.example.mentor_connect.dto.MentorshipRequestDTO;
import com.example.mentor_connect.service.MentorshipRequestService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/requests")
public class MentorshipRequestController {

    private final MentorshipRequestService requestService;

    public MentorshipRequestController(MentorshipRequestService requestService) {
        this.requestService = requestService;
    }

    @PostMapping
    public String sendRequest(@RequestBody MentorshipRequestDTO requestDTO) {
        requestService.sendRequest(requestDTO);
        return "Request sent successfully";
    }
}