package com.clipsync.backend.repository;

import com.clipsync.backend.model.Clip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Repository
public interface ClipRepository extends JpaRepository<Clip, Long> {
    
    // Finds all clips for a specific room
    List<Clip> findAllBySessionIdOrderByTimestampDesc(String sessionId);
    
    // FIX: This assumes you want to delete all clips in a session
    @Transactional
    void deleteAllBySessionId(String sessionId);
}