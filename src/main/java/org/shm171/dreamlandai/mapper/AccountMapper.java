package org.shm171.dreamlandai.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueMappingStrategy;
import org.shm171.dreamlandai.dto.account.RegisterDto;
import org.shm171.dreamlandai.entity.Account;

import java.time.LocalDateTime;

@Mapper(componentModel = "spring")
public interface AccountMapper {
    @BeanMapping(nullValueMappingStrategy = NullValueMappingStrategy.RETURN_DEFAULT)
    @Mapping(target="id",ignore = true)
    @Mapping(target="createTime",expression="java(now)")
    @Mapping(target="updateTime",expression="java(now)")
    Account toAccount(RegisterDto registerDto,LocalDateTime now);
}
