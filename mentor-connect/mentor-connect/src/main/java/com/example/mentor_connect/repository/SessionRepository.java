package com.example.mentor_connect.repository;

import com.example.mentor_connect.model.Session;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepository extends JpaRepository<Session, Long> {
}