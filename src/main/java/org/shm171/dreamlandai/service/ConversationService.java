package org.shm171.dreamlandai.service;

import lombok.AllArgsConstructor;
import org.shm171.dreamlandai.dto.result.ConversationDto;
import org.shm171.dreamlandai.repository.ConversationRepository;
import org.shm171.dreamlandai.repository.MessageRepsitory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ConversationService {
    private final MessageRepsitory messageRepsitory;
    private final ConversationRepository conversationRepository;
    public ResponseEntity<ConversationDto> submitConversation(){
        //先瞎写的，先让AI生成title然后再注册conversation
        var conversationdto = new ConversationDto();
        return ResponseEntity.ok(conversationdto);
    }
}
