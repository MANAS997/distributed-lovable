package com.example.intelligence_service.mapper;


import com.example.intelligence_service.dto.chat.ChatResponse;
import com.example.intelligence_service.entity.ChatMessage;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ChatMapper {
    List<ChatResponse> fromListOfChatMessage(List<ChatMessage> chatMessageList);
}
