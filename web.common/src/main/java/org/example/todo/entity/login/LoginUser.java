package org.example.todo.entity.login;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginUser {
    private Long id;
    private String username;
    private String password;
    private String kanaName;
    private String roleName;

}
