package com.example.locally;

public class UserModel {

    String name, email;

    public UserModel() {}

    public UserModel(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}

