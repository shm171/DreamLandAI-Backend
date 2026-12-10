package org.shm171.dreamlandai.dto.account;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

//传入的档案形式
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProfileDto {
    private Map<String,Object> showProfile;
}
