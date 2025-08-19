package org.example.todo.dto.login;

import lombok.Getter;
import org.example.todo.entity.login.LoginUser;

@Getter
public class AccountResponseDto {
    private Long id;

    private String username;

    public AccountResponseDto(LoginUser loginUser){
        this.id = loginUser.getId();
        this.username = loginUser.getUsername();
    }

}
