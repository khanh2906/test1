package com.library.model;

public class User {
    public String id;
    public String fullName;
    public String role;

    public User(String id, String fullName, String role) {
        this.id = id;
        this.fullName = fullName;
        this.role = role;
    }

    @Override
    public String toString() {
        return id + " - " + fullName + " - " + role;
    }
}