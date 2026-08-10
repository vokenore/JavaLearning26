package com.vokennore.dto;

import com.vokennore.entity.Subscription;

import java.time.LocalDate;

public class SubscriptionDto {

    private Long userId;
    private Long courseId;
    private Long currentLesson;
    private LocalDate startDate;
    private Boolean isFinished;
    private Long mentorId;

    public SubscriptionDto() {
    }

    public SubscriptionDto(Long userId, Long courseId, Long currentLesson,
                            LocalDate startDate, Boolean isFinished, Long mentorId) {
        this.userId = userId;
        this.courseId = courseId;
        this.currentLesson = currentLesson;
        this.startDate = startDate;
        this.isFinished = isFinished;
        this.mentorId = mentorId;
    }

    public static SubscriptionDto fromEntity(Subscription entity) {
        return new SubscriptionDto(
                entity.getStudent().getUserId(),
                entity.getCourse().getCourseId(),
                entity.getCurrentLesson() != null ? entity.getCurrentLesson().getLessonId() : null,
                entity.getStartDate(),
                entity.getIsFinished(),
                entity.getMentor() != null ? entity.getMentor().getUserId() : null);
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
