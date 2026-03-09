package com.example.mentor_connect.repository;

import com.example.mentor_connect.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {
}