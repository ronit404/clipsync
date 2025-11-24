package com.clipsync.backend.model;

public class ClipboardPayload {
    private String text;

    // Empty constructor needed for JSON
    public ClipboardPayload() {}

    public ClipboardPayload(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}