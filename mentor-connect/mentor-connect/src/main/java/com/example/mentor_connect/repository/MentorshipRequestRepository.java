package com.example.mentor_connect.repository;

import com.example.mentor_connect.model.MentorshipRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MentorshipRequestRepository extends JpaRepository<MentorshipRequest, Long> {
}