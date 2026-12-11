package org.shm171.dreamlandai.dto.calling;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsageDto {
    private Long monthlyUsage;
    private Long monthlyUsed;
    private Long fiveHoursUsage;
    private Long fiveHoursUsed;
}
