package com.vokennore.dto;

import com.vokennore.entity.Role;
import com.vokennore.entity.User;

public class UserDto {

    private Long userId;
    private String email;
    private Role role;

    public UserDto() {
    }

    public UserDto(Long userId, String email, Role role) {
        this.userId = userId;
        this.email = email;
        this.role = role;
    }

    public static UserDto fromEntity(User entity) {
        return new UserDto(entity.getUserId(), entity.getEmail(), entity.getRole());
    }

    public User toEntity() {
        return new User(userId, email, null, role);
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
