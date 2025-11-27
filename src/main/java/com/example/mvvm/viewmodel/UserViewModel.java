package com.example.mvvm.viewmodel;

import com.example.mvvm.model.User;

public class UserViewModel {
    private String name;
    private String email;

    public UserViewModel(User user) {
        this.name = "name: " + user.getName();
        this.email = "email: " +user.getEmail();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}