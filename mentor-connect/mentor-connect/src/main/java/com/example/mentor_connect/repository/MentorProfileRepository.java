package com.example.mentor_connect.repository;

import com.example.mentor_connect.model.MentorProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MentorProfileRepository extends JpaRepository<MentorProfile, Long> {
}