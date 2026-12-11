package org.shm171.dreamlandai.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueMappingStrategy;
import org.shm171.dreamlandai.dto.calling.SubscriptionDto;
import org.shm171.dreamlandai.entity.Subscription;

import java.time.LocalDateTime;

@Mapper(componentModel = "spring")
public interface SubscriptionMapper {
    @BeanMapping(nullValueMappingStrategy = NullValueMappingStrategy.RETURN_DEFAULT)
    @Mapping(target="id",ignore = true)
    @Mapping(target="accountId",expression="java(dto.getAccount())")
    //到时候用户订阅的时候需要加上
    @Mapping(target="expiresAt",ignore = true)
    @Mapping(target="monthlyResetAt",expression="java(now.plusMonths(1))")
    @Mapping(target="fiveHoursResetAt",expression="java(now.plusHours(5))")
    Subscription toSubscription(SubscriptionDto dto,LocalDateTime now);
}
