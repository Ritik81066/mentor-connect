package com.example.mentor_connect.dto;

public class MentorshipRequestDTO {

    private Long mentorId;
    private Long menteeId;
    private String message;

    public MentorshipRequestDTO() {}

    public Long getMentorId() {
        return mentorId;
    }

    public void setMentorId(Long mentorId) {
        this.mentorId = mentorId;
    }

    public Long getMenteeId() {
        return menteeId;
    }

    public void setMenteeId(Long menteeId) {
        this.menteeId = menteeId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}