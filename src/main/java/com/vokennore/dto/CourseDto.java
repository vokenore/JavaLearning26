package com.vokennore.dto;

import com.vokennore.entity.Course;
import com.vokennore.entity.Difficulty;

public class CourseDto {

    private Long courseId;
    private String name;
    private Difficulty difficulty;
    private String description;

    public CourseDto() {
    }

    public CourseDto(Long courseId, String name, Difficulty difficulty, String description) {
        this.courseId = courseId;
        this.name = name;
        this.difficulty = difficulty;
        this.description = description;
    }

    public static CourseDto fromEntity(Course entity) {
        return new CourseDto(entity.getCourseId(), entity.getName(), entity.getDifficulty(), entity.getDescription());
    }

    public Course toEntity() {
        return new Course(courseId, name, difficulty, description);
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

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
