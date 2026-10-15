package com.vokennore.dto;

public class SubscriptionProgressDto {

    private Long currentLesson;
    private Boolean isFinished;

    public SubscriptionProgressDto() {
    }

    public SubscriptionProgressDto(Long currentLesson, Boolean isFinished) {
        this.currentLesson = currentLesson;
        this.isFinished = isFinished;
    }

    public Long getCurrentLesson() {
        return currentLesson;
    }

    public void setCurrentLesson(Long currentLesson) {
        this.currentLesson = currentLesson;
    }

    public Boolean getIsFinished() {
        return isFinished;
    }

    public void setIsFinished(Boolean isFinished) {
        this.isFinished = isFinished;
    }
}
