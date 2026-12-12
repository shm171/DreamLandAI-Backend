package org.shm171.dreamlandai.dto.result;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ConversationDto {
    private Long conversation_id;
    private String title;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
}
