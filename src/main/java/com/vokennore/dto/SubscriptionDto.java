package com.vokennore.dto;

import java.time.LocalDate;

public class SubscriptionDto {

    private Integer userId;
    private Integer courseId;
    private Integer currentLesson;
    private LocalDate startDate;
    private Boolean isFinished;
    private Integer mentorId;

    public SubscriptionDto() {
    }

    public SubscriptionDto(Integer userId, Integer courseId, Integer currentLesson,
                           LocalDate startDate, Boolean isFinished, Integer mentorId) {
        this.userId = userId;
        this.courseId = courseId;
        this.currentLesson = currentLesson;
        this.startDate = startDate;
        this.isFinished = isFinished;
        this.mentorId = mentorId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getCourseId() {
        return courseId;
    }

    public void setCourseId(Integer courseId) {
        this.courseId = courseId;
    }

    public Integer getCurrentLesson() {
        return currentLesson;
    }

    public void setCurrentLesson(Integer currentLesson) {
        this.currentLesson = currentLesson;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public Boolean getIsFinished() {
        return isFinished;
    }

    public void setIsFinished(Boolean isFinished) {
        this.isFinished = isFinished;
    }

    public Integer getMentorId() {
        return mentorId;
    }

    public void setMentorId(Integer mentorId) {
        this.mentorId = mentorId;
    }
}