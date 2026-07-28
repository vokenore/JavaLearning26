package com.vokennore.dto;

public class TaskDto {

    private Integer taskId;
    private Integer lessonId;
    private String content;
    private String rightAnswer;

    public TaskDto() {
    }

    public TaskDto(Integer taskId, Integer lessonId, String content, String rightAnswer) {
        this.taskId = taskId;
        this.lessonId = lessonId;
        this.content = content;
        this.rightAnswer = rightAnswer;
    }

    public Integer getTaskId() {
        return taskId;
    }

    public void setTaskId(Integer taskId) {
        this.taskId = taskId;
    }

    public Integer getLessonId() {
        return lessonId;
    }

    public void setLessonId(Integer lessonId) {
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