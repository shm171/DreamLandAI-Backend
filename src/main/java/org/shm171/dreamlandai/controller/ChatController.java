package org.shm171.dreamlandai.controller;

import lombok.AllArgsConstructor;
import org.shm171.dreamlandai.dto.result.ConversationDto;
import org.shm171.dreamlandai.service.ConversationService;
import org.shm171.dreamlandai.service.ModelDiscoveryService;
import org.shm171.dreamlandai.service.ModelSubscriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/dreamland/chat")
public class ChatController {
    private final ConversationService conversationService;
    private final ModelDiscoveryService modelDiscoveryService;
    private final ModelSubscriptionService modelSubscriptionService;
    public ResponseEntity<ConversationDto> addConversation(){
        //先瞎写的，之后肯定不是这个
        return conversationService.submitConversation();
    }
}
