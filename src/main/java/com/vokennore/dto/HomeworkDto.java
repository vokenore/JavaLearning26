package com.vokennore.dto;

import com.vokennore.entity.Homework;

public class HomeworkDto {

    private Long id;
    private Long lessonId;
    private String content;
    private String answer;

    public HomeworkDto() {
    }

    public HomeworkDto(Long id, Long lessonId, String content, String answer) {
        this.id = id;
        this.lessonId = lessonId;
        this.content = content;
        this.answer = answer;
    }

    public static HomeworkDto fromEntity(Homework entity) {
        return new HomeworkDto(entity.getId(), entity.getLesson().getId(), entity.getContent(), entity.getAnswer());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }
}
