package com.example.intelligence_service.entity;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@Getter
@Setter
public class ChatSessionId {
    Long projectId;
    Long userId;
}
