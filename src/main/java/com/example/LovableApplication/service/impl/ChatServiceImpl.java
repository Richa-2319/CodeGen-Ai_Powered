package com.example.LovableApplication.service.impl;

import com.example.LovableApplication.dto.chat.ChatResponse;
import com.example.LovableApplication.entity.ChatMessage;
import com.example.LovableApplication.entity.ChatSession;
import com.example.LovableApplication.entity.ChatSessionId;
import com.example.LovableApplication.mapper.ChatMapper;
import com.example.LovableApplication.repository.ChatMessageRepository;
import com.example.LovableApplication.repository.ChatSessionRepository;
import com.example.LovableApplication.security.AuthUtil;
import com.example.LovableApplication.service.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChatServiceImpl implements ChatService {

    private final ChatMessageRepository chatMessageRepository;
    private final ChatSessionRepository chatSessionRepository;
    private final AuthUtil authUtil;
    private final ChatMapper chatMapper;

    @Override
    public List<ChatResponse> getProjectChatHistory(Long projectId) {
        Long userId = authUtil.getCurrentUserId();

        ChatSession chatSession = chatSessionRepository.getReferenceById(
                new ChatSessionId(projectId, userId)
        );

        List<ChatMessage> chatMessageList = chatMessageRepository.findByChatSession(chatSession);

        return chatMapper.fromListOfChatMessage(chatMessageList);
    }
}

