package com.clipsync.backend.controller;

import com.clipsync.backend.model.ChatSession;

import com.clipsync.backend.model.Clip;
import com.clipsync.backend.model.ClipboardPayload;
import com.clipsync.backend.repository.ChatSessionRepository;
import com.clipsync.backend.repository.ClipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class ClipboardController {

    @Autowired private ClipRepository clipRepository;
    @Autowired private ChatSessionRepository sessionRepository;
    @Autowired private SimpMessagingTemplate template;

    @GetMapping("/api/history/{sessionId}")
    public Object getHistory(@PathVariable String sessionId, @RequestParam(required = false) String password) {
        ChatSession session = sessionRepository.findById(sessionId).orElse(null);
        if (session != null && session.getPassword() != null && !session.getPassword().isEmpty()) {
            if (password == null || !password.equals(session.getPassword())) return Map.of("error", "LOCKED");
        }
        return clipRepository.findAllBySessionIdOrderByTimestampDesc(sessionId);
    }

    @PostMapping("/api/session/create")
    public void createSession(@RequestBody Map<String, String> body) {
        sessionRepository.save(new ChatSession(body.get("id"), body.get("password")));
    }

    @PutMapping("/api/session/{sessionId}/security")
    public void updateSecurity(@PathVariable String sessionId, @RequestBody Map<String, String> body) {
        ChatSession session = sessionRepository.findById(sessionId).orElse(new ChatSession(sessionId, ""));
        session.setPassword(body.get("password"));
        sessionRepository.save(session);
    }

    @DeleteMapping("/api/session/{sessionId}")
    public void deleteSession(@PathVariable String sessionId) {
        clipRepository.deleteAllBySessionId(sessionId);
        sessionRepository.deleteById(sessionId);
    }

    // --- FIX IS HERE ---
    @MessageMapping("/send/{sessionId}")
    public void sendToRoom(@DestinationVariable String sessionId, ClipboardPayload payload) {
        Clip clip = new Clip(payload.getText(), sessionId);
        clipRepository.save(clip);
        // SEND THE WHOLE CLIP (WITH ID), NOT JUST PAYLOAD
        template.convertAndSend("/topic/clipboard/" + sessionId, clip);
    }

    @PutMapping("/api/clips/{id}")
    public void updateClip(@PathVariable Long id, @RequestBody Map<String, String> body) {
        Clip clip = clipRepository.findById(id).orElse(null);
        if(clip != null) {
            if(body.containsKey("text")) clip.setText(body.get("text"));
            if(body.containsKey("note")) clip.setNote(body.get("note"));
            clipRepository.save(clip);
            // Send "REFRESH" so clients reload to see changes
            template.convertAndSend("/topic/clipboard/" + clip.getSessionId(), new Clip("REFRESH:::ALL", clip.getSessionId()));
        }
    }

    @DeleteMapping("/api/clips/{id}")
    public void deleteClip(@PathVariable Long id) {
        Clip c = clipRepository.findById(id).orElse(null);
        if(c != null) {
            String sid = c.getSessionId();
            clipRepository.deleteById(id);
            template.convertAndSend("/topic/clipboard/" + sid, new Clip("DELETE:::" + id, sid));
        }
    }
}