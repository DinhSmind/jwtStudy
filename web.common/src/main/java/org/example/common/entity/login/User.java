package org.example.common.entity.login;

import lombok.*;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Integer id;
    private String username;
    private String fullName;
    private String password;
    private String kanaName;
    private String roleName;

}
