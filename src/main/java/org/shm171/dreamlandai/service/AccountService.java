package org.shm171.dreamlandai.service;

import lombok.AllArgsConstructor;
import org.shm171.dreamlandai.dto.account.ProfileDto;
import org.shm171.dreamlandai.dto.account.RegisterDto;
import org.shm171.dreamlandai.dto.account.RegisterResponseDto;
import org.shm171.dreamlandai.dto.calling.SubscriptionDto;
import org.shm171.dreamlandai.entity.Account;
import org.shm171.dreamlandai.entity.Profile;
import org.shm171.dreamlandai.global.exception.ResorceExistException;
import org.shm171.dreamlandai.mapper.AccountMapper;
import org.shm171.dreamlandai.mapper.SubscriptionMapper;
import org.shm171.dreamlandai.repository.AccountRepository;
import org.shm171.dreamlandai.repository.ProfileRepository;
import org.shm171.dreamlandai.repository.SubscriptionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@AllArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;
    private final ProfileRepository profileRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final SubscriptionMapper subscriptionMapper;
    private final AccountMapper accountMapper;
    private class ProfileDtoBuilder{
        public static ProfileDto build(Map<String,Object> m){
            //以后会加入更多逻辑，所以我在这里使用内部类建造者模式
            return new ProfileDto(m);
        }
        
    }
    @Transactional
    public RegisterResponseDto doRegistry(RegisterDto registerDto) throws ResorceExistException {
        var now = LocalDateTime.now();
        var a = accountMapper.toAccount(registerDto,now);
        if(accountRepository.existsByEmail(a.getEmail())){
            throw new ResorceExistException("email exists");
        }
        Account account = accountRepository.save(a);
        String username = registerDto.getUsername();
        //档案会扩展，以后可能还加入日均用量统计等功能，profileDto为了前端能够方便展示
        Profile profile = new Profile(account,username);
        profileRepository.save(profile);
        //构建profileDto
        Map<String,Object> m = Map.of("nickname",username);
        var pto = ProfileDtoBuilder.build(m);
        //初始化订阅，一开始是免费的
        var subDto = new SubscriptionDto(account,(byte)0,10000L,0L,100L,0L);
        var sub = subscriptionMapper.toSubscription(subDto,now);
        subscriptionRepository.save(sub);
        return new RegisterResponseDto(account.getId(),account.getEmail(),sub,pto);
    }
}
