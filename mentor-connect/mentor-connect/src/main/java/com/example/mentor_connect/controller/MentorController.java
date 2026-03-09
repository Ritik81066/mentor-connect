package com.example.mentor_connect.controller;

import com.example.mentor_connect.dto.MentorResponse;
import com.example.mentor_connect.service.MentorService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mentors")
public class MentorController {

    private final MentorService mentorService;

    public MentorController(MentorService mentorService) {
        this.mentorService = mentorService;
    }

    @GetMapping
    public List<MentorResponse> getAllMentors() {
        return mentorService.getAllMentors();
    }
}