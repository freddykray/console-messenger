package by.freddykray.study_project.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class ChatMessageRequest {
    private String sender;
    private String content;
    private Instant timestamp;
}
