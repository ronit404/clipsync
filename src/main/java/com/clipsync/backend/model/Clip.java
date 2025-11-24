package com.clipsync.backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Clip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 5000)
    private String text;

    private String sessionId;
    
    @Column(length = 1000)
    private String note; // Ensure this exists!

    private LocalDateTime timestamp;

    public Clip() {}

    public Clip(String text, String sessionId) {
        this.text = text;
        this.sessionId = sessionId;
        this.timestamp = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; } // This fixes the .setNote error
    public LocalDateTime getTimestamp() { return timestamp; }
}