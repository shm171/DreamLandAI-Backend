package org.shm171.dreamlandai.controller;

import lombok.AllArgsConstructor;
import org.shm171.dreamlandai.dto.account.RegisterDto;
import org.shm171.dreamlandai.dto.account.RegisterResponseDto;
import org.shm171.dreamlandai.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/dreamland")
@AllArgsConstructor
public class AccountController {
    private final AccountService accountService;
    @PostMapping("/regist")
    public ResponseEntity<RegisterResponseDto> regist(@RequestBody RegisterDto registerDto,
                                                      UriComponentsBuilder builder
    ){
        var response = accountService.doRegistry(registerDto);
        URI uri = builder
                .path("/dreamland/regist/{id}")
                .buildAndExpand(response.getId())
                .toUri();
        return ResponseEntity.created(uri).body(response);
    }
}
