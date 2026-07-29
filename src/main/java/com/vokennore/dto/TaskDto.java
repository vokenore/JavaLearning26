package com.vokennore.dto;

import com.vokennore.entity.Task;

public class TaskDto {

    private Long taskId;
    private Long lessonId;
    private String content;
    private String rightAnswer;

    public TaskDto() {
    }

    public TaskDto(Long taskId, Long lessonId, String content, String rightAnswer) {
        this.taskId = taskId;
        this.lessonId = lessonId;
        this.content = content;
        this.rightAnswer = rightAnswer;
    }

    public static TaskDto fromEntity(Task entity) {
        return new TaskDto(entity.getTaskId(), entity.getLessonId(), entity.getContent(), entity.getRightAnswer());
    }

    public Task toEntity() {
        return new Task(taskId, lessonId, content, rightAnswer);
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
