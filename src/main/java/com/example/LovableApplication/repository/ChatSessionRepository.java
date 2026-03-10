package com.example.LovableApplication.repository;

import com.example.LovableApplication.entity.ChatSession;
import com.example.LovableApplication.entity.ChatSessionId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatSessionRepository extends JpaRepository<ChatSession, ChatSessionId> {
}
