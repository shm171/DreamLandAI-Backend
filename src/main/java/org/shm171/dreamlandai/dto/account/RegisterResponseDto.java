package org.shm171.dreamlandai.dto.account;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.shm171.dreamlandai.entity.Subscription;

//回馈的注册格式，订阅暂时返回实体，JSON自动会解析的
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterResponseDto {
    private Long id;
    private String email;
    private Subscription subscription;
    private ProfileDto profileDto;
}
