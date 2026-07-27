package com.vokennore.dto;

public class LessonDto {

    private Integer lessonId;
    private Integer courseId;
    private String name;
    private Integer chapter;
    private String content;

    public LessonDto() {
    }

    public LessonDto(Integer lessonId, Integer courseId, String name, Integer chapter, String content) {
        this.lessonId = lessonId;
        this.courseId = courseId;
        this.name = name;
        this.chapter = chapter;
        this.content = content;
    }

    public Integer getLessonId() {
        return lessonId;
    }

    public void setLessonId(Integer lessonId) {
        this.lessonId = lessonId;
    }

    public Integer getCourseId() {
        return courseId;
    }

    public void setCourseId(Integer courseId) {
        this.courseId = courseId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getChapter() {
        return chapter;
    }

    public void setChapter(Integer chapter) {
        this.chapter = chapter;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}