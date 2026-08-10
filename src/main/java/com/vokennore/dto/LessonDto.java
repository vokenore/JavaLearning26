package com.vokennore.dto;

import com.vokennore.entity.Lesson;

public class LessonDto {

    private Long lessonId;
    private Long courseId;
    private String name;
    private Integer chapter;
    private String content;

    public LessonDto() {
    }

    public LessonDto(Long lessonId, Long courseId, String name, Integer chapter, String content) {
        this.lessonId = lessonId;
        this.courseId = courseId;
        this.name = name;
        this.chapter = chapter;
        this.content = content;
    }

    public static LessonDto fromEntity(Lesson entity) {
        return new LessonDto(entity.getLessonId(), entity.getCourse().getCourseId(), entity.getName(),
                entity.getChapter(), entity.getContent());
    }

    public Long getLessonId() {
        return lessonId;
    }

    public void setLessonId(Long lessonId) {
        this.lessonId = lessonId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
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
