package org.shm171.dreamlandai.dto.calling;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.shm171.dreamlandai.entity.Account;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubscriptionDto {
    private Account account;
    private Byte plan;
    private Long monthlyQuota;
    private Long monthlyUsed;
    private Long fiveHoursQuota;
    private Long fiveHoursUsed;
}
