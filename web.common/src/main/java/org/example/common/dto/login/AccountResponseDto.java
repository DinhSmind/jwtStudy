package org.example.common.dto.login;

import lombok.Getter;
import lombok.Setter;
import org.example.common.entity.login.User;

@Getter
@Setter
public class AccountResponseDto {
    private String token;
    private String roleName;
    private String username;

    public AccountResponseDto(String token,String username,String roleName){
        this.token = token;
        this.username = username;
        this.roleName = roleName;
    }
}
