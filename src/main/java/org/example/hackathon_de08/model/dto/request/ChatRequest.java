package org.example.hackathon_de08.model.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter @Builder
public class ChatRequest {
    private String conversationId;
    private String message;
}
