package com.vokennore.entity;

public class UserProfile {

    private Long userId;
    private String avatarUrl;
    private String phoneNumber;
    private String firstName;
    private String lastName;

    public UserProfile() {
    }

    public UserProfile(Long userId, String avatarUrl, String phoneNumber, String firstName, String lastName) {
        this.userId = userId;
        this.avatarUrl = avatarUrl;
        this.phoneNumber = phoneNumber;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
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
