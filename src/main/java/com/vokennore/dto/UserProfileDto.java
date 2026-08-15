package com.vokennore.dto;

import com.vokennore.entity.UserProfile;

public class UserProfileDto {

    private Long id;
    private Long userId;
    private String avatarUrl;
    private String phoneNumber;
    private String firstName;
    private String lastName;

    public UserProfileDto() {
    }

    public UserProfileDto(Long id, Long userId, String avatarUrl, String phoneNumber, String firstName, String lastName) {
        this.id = id;
        this.userId = userId;
        this.avatarUrl = avatarUrl;
        this.phoneNumber = phoneNumber;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public static UserProfileDto fromEntity(UserProfile entity) {
        return new UserProfileDto(entity.getId(), entity.getUser().getId(), entity.getAvatarUrl(),
                entity.getPhoneNumber(), entity.getFirstName(), entity.getLastName());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
