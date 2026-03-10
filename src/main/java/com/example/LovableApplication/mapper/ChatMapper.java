package com.example.LovableApplication.mapper;

import com.example.LovableApplication.dto.chat.ChatResponse;
import com.example.LovableApplication.entity.ChatMessage;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ChatMapper {
    List<ChatResponse> fromListOfChatMessage(List<ChatMessage> chatMessageList);
}