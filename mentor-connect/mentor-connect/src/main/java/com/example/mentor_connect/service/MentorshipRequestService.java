package com.example.mentor_connect.service;

import com.example.mentor_connect.dto.MentorshipRequestDTO;
import com.example.mentor_connect.model.MentorshipRequest;
import com.example.mentor_connect.model.User;
import com.example.mentor_connect.repository.MentorshipRequestRepository;
import com.example.mentor_connect.repository.UserRepository;

import org.springframework.stereotype.Service;

@Service
public class MentorshipRequestService {

    private final MentorshipRequestRepository requestRepository;
    private final UserRepository userRepository;

    public MentorshipRequestService(
            MentorshipRequestRepository requestRepository,
            UserRepository userRepository) {

        this.requestRepository = requestRepository;
        this.userRepository = userRepository;
    }

    public void sendRequest(MentorshipRequestDTO dto) {

        User mentor = userRepository.findById(dto.getMentorId())
                .orElseThrow(() -> new RuntimeException("Mentor not found"));

        User mentee = userRepository.findById(dto.getMenteeId())
                .orElseThrow(() -> new RuntimeException("Mentee not found"));

        MentorshipRequest request = new MentorshipRequest();

        request.setMentor(mentor);
        request.setMentee(mentee);
        request.setMessage(dto.getMessage());
        request.setStatus("PENDING");

        requestRepository.save(request);
    }
}