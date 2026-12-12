package org.shm171.dreamlandai.dto.result;

import lombok.Data;
import org.shm171.dreamlandai.entity.Message;

import java.util.List;

@Data
public class CallBackDto {
    private Long conversation_id;
    private List<Message> messages;
}
