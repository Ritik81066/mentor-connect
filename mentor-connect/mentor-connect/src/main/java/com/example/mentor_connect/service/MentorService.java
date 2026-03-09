package com.example.mentor_connect.service;

import com.example.mentor_connect.dto.MentorResponse;
import com.example.mentor_connect.model.MentorProfile;
import com.example.mentor_connect.repository.MentorProfileRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MentorService {

    private final MentorProfileRepository mentorProfileRepository;

    public MentorService(MentorProfileRepository mentorProfileRepository) {
        this.mentorProfileRepository = mentorProfileRepository;
    }

    public List<MentorResponse> getAllMentors() {

        List<MentorProfile> mentors =
                mentorProfileRepository.findAll();

        return mentors.stream()
                .map(m -> new MentorResponse(
                        m.getUser().getId(),
                        m.getUser().getName(),
                        m.getExpertise(),
                        m.getRating()))
                .collect(Collectors.toList());
    }
}