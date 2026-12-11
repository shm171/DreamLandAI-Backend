package org.shm171.dreamlandai.dto.calling;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TimeStampDto {
    private LocalDateTime expiredTime;
    private LocalDateTime monthlyResetAt;
    private LocalDateTime fiveHoursResetAt;
}
