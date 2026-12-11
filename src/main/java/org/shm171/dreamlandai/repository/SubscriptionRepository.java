package org.shm171.dreamlandai.repository;

import org.shm171.dreamlandai.dto.calling.TimeStampDto;
import org.shm171.dreamlandai.entity.Account;
import org.shm171.dreamlandai.entity.Subscription;
import org.shm171.dreamlandai.dto.calling.UsageDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription,Long> {
    @Query("""
    select new org.shm171.dreamlandai.dto.calling.UsageDto(
        s.monthlyQuota,
        s.monthlyUsed,
        s.fiveHoursQuota,
        s.fiveHoursUsed
    ) from Subscription s
    where s.accountId = :account
""")
    List<UsageDto> getUsage(@Param("account") Account account);
    @Query("""
    select new org.shm171.dreamlandai.dto.calling.TimeStampDto(
        s.expiresAt,
        s.monthlyResetAt,
        s.fiveHoursResetAt
    ) from Subscription s
    where s.accountId = :account
""")
    List<TimeStampDto> getTimeStamp(@Param("account") Account account);
}
