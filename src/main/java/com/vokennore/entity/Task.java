package com.vokennore.entity;

public class Task {

    private Long taskId;
    private Long lessonId;
    private String content;
    private String rightAnswer;

    public Task() {
    }

    public Task(Long taskId, Long lessonId, String content, String rightAnswer) {
        this.taskId = taskId;
        this.lessonId = lessonId;
        this.content = content;
        this.rightAnswer = rightAnswer;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public Long getLessonId() {
        return lessonId;
    }

    public void setLessonId(Long lessonId) {
        this.lessonId = lessonId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getRightAnswer() {
        return rightAnswer;
    }

    public void setRightAnswer(String rightAnswer) {
        this.rightAnswer = rightAnswer;
    }
}
