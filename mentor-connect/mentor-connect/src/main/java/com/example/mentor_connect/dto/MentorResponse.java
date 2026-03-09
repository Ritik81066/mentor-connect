package com.example.mentor_connect.dto;

public class MentorResponse {

    private Long mentorId;
    private String name;
    private String expertise;
    private Double rating;

    public MentorResponse() {}

    public MentorResponse(Long mentorId, String name, String expertise, Double rating) {
        this.mentorId = mentorId;
        this.name = name;
        this.expertise = expertise;
        this.rating = rating;
    }

    public Long getMentorId() {
        return mentorId;
    }

    public String getName() {
        return name;
    }

    public String getExpertise() {
        return expertise;
    }

    public Double getRating() {
        return rating;
    }
}