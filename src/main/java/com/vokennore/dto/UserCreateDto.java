package com.vokennore.dto;

import com.vokennore.entity.Role;
import com.vokennore.entity.User;

public class UserCreateDto {

    private String email;
    private String password;
    private Role role;

    public UserCreateDto() {
    }

    public UserCreateDto(String email, String password, Role role) {
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public User toEntity() {
        return new User(null, email, password, role);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
