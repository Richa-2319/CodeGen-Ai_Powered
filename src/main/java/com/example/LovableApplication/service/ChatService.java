package com.example.LovableApplication.service;

import com.example.LovableApplication.dto.chat.ChatResponse;

import java.util.List;

public interface ChatService {

    List<ChatResponse> getProjectChatHistory(Long projectId);
}
