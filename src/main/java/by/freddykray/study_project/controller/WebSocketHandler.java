package by.freddykray.study_project.controller;

import by.freddykray.study_project.dto.ChatMessageRequest;
import by.freddykray.study_project.dto.ChatMessageResponse;
import by.freddykray.study_project.service.WebSocketService;
import lombok.AllArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.stereotype.Controller;

@Controller
@AllArgsConstructor
public class WebSocketHandler {

    private final WebSocketService service;

    @MessageMapping("/chat.send")
    @SendTo("/topic/chat")
    public ChatMessageResponse send(ChatMessageRequest chatMessage, SimpMessageHeaderAccessor headerAccessor) {
        Object username = headerAccessor.getSessionAttributes().get("username");
        return service.send(chatMessage, username.toString());
    }
}
