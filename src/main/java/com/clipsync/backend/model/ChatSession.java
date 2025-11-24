package com.clipsync.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ChatSession {
    @Id
    private String id; // The Session UUID
    private String password; // The Password (null if public)

    public ChatSession() {}
    public ChatSession(String id, String password) {
        this.id = id;
        this.password = password;
    }
    // Getters & Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}