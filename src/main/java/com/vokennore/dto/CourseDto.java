package com.vokennore.dto;

public class CourseDto {

    private Integer courseId;
    private String name;
    private String difficulty;
    private String description;

    public CourseDto() {
    }

    public CourseDto(Integer courseId, String name, String difficulty, String description) {
        this.courseId = courseId;
        this.name = name;
        this.difficulty = difficulty;
        this.description = description;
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

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}