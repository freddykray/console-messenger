package by.freddykray.study_project.mapper;

import by.freddykray.study_project.dto.ChatMessageRequest;
import by.freddykray.study_project.dto.ChatMessageResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WebSocketMapper {

    @Mapping(target = "sender", source = "sender")
    @Mapping(target = "content", source = "request.content")
  ChatMessageResponse toSend(ChatMessageRequest request, String sender);
}
