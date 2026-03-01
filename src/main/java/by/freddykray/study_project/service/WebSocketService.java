package by.freddykray.study_project.service;

import by.freddykray.study_project.dto.ChatMessageRequest;
import by.freddykray.study_project.dto.ChatMessageResponse;
import by.freddykray.study_project.exception.UnauthorizedException;
import by.freddykray.study_project.mapper.WebSocketMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@AllArgsConstructor
public class WebSocketService {

    private final WebSocketMapper mapper;

    public ChatMessageResponse send(ChatMessageRequest request, String username) {
        if (username == null) {
            throw new UnauthorizedException();
        }
        ChatMessageResponse chatMessageResponse = mapper.toSend(request, username);
        chatMessageResponse.setTimestamp(Instant.now());
        return chatMessageResponse;
    }
}
