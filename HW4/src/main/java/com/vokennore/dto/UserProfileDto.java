package com.vokennore.dto;

public class UserProfileDto {

    private Integer userId;
    private String avatarUrl;
    private String phoneNumber;
    private String email;
    private String firstName;
    private String lastName;

    public UserProfileDto() {
    }

    public UserProfileDto(Integer userId, String avatarUrl, String phoneNumber,
                          String email, String firstName, String lastName) {
        this.userId = userId;
        this.avatarUrl = avatarUrl;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}