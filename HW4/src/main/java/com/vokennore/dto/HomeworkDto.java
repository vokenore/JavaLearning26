package com.vokennore.dto;

public class HomeworkDto {

    private Integer lessonId;
    private String content;
    private String answer;

    public HomeworkDto() {
    }

    public HomeworkDto(Integer lessonId, String content, String answer) {
        this.lessonId = lessonId;
        this.content = content;
        this.answer = answer;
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

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }
}