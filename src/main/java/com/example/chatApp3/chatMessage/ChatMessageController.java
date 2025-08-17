package com.example.chatApp3.chatMessage;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ChatMessageController {

    private final SimpMessagingTemplate simpMessagingTemplate;
    private final ChatMessageService chatMessageService;

    @MessageMapping("/chat")
    public void processMessage(@Payload ChatMessage chatMessage){
        ChatMessage savedChatMessage = chatMessageService.save(chatMessage);
        ChatNotification chatNotification = ChatNotification.builder()
                .id(savedChatMessage.getId())
                .senderId(savedChatMessage.getSenderId())
                .recipientId(savedChatMessage.getRecipientId())
                .content(savedChatMessage.getContent())
                .build();
        simpMessagingTemplate.convertAndSendToUser
                (savedChatMessage.getRecipientId(), "/queue/messages", chatNotification);
    }

    @MessageMapping("/group/{groupId}")
    public void processGroupMessage(@DestinationVariable("groupId") String groupId, @Payload ChatMessage chatMessage){
        chatMessage.setGroupId(groupId);
        ChatMessage savedChatMessage = chatMessageService.save(chatMessage);
        ChatNotification chatNotification = ChatNotification.builder()
                .id(savedChatMessage.getId())
                .senderId(savedChatMessage.getSenderId())
                .recipientId(savedChatMessage.getRecipientId())
                .content(savedChatMessage.getContent())
                .build();

        simpMessagingTemplate.convertAndSend("/topic/group/" + groupId, chatNotification);
    }

    @GetMapping("/messages/{senderId}/{recipientId}")
    public ResponseEntity<List<ChatMessage>> findChatMessages(@PathVariable("senderId") String senderId,
                                                              @PathVariable("recipientId") String recipientId){
        return ResponseEntity.ok(chatMessageService.findChatMessage(senderId, recipientId));
    }

    @GetMapping("/group/{groupId}")
    public ResponseEntity<List<ChatMessage>> findGroupChatMessages(@PathVariable("groupId") String groupId){
        return ResponseEntity.ok(chatMessageService.findGroupChatMessage(groupId));
    }
}
