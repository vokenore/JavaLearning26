package com.vokennore.entity;

public class Homework {

    private Long lessonId;
    private String content;
    private String answer;

    public Homework() {
    }

    public Homework(Long lessonId, String content, String answer) {
        this.lessonId = lessonId;
        this.content = content;
        this.answer = answer;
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
