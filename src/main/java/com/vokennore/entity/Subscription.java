package com.vokennore.entity;

import java.time.LocalDate;

public class Subscription {

    private Long userId;
    private Long courseId;
    private Long currentLesson;
    private LocalDate startDate;
    private Boolean isFinished;
    private Long mentorId;

    public Subscription() {
    }

    public Subscription(Long userId, Long courseId, Long currentLesson,
                         LocalDate startDate, Boolean isFinished, Long mentorId) {
        this.userId = userId;
        this.courseId = courseId;
        this.currentLesson = currentLesson;
        this.startDate = startDate;
        this.isFinished = isFinished;
        this.mentorId = mentorId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public Long getCurrentLesson() {
        return currentLesson;
    }

    public void setCurrentLesson(Long currentLesson) {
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

    public Long getMentorId() {
        return mentorId;
    }

    public void setMentorId(Long mentorId) {
        this.mentorId = mentorId;
    }
}
