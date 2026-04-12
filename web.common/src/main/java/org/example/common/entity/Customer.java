package org.example.common.entity;

import lombok.*;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class Customer {
    private Integer id;
    private String name;
    private Integer age;
    private Gender gender;
    private Integer genderCode;
    private String zipcode;
    private String address1;
    private String address2;
    private String password;
    private String email;
    private String telephone;

    public enum Gender{
        MALE(1,"男性"),
        FEMALE(2,"女性");

        @Getter
        private final int id;
        @Getter
        private final String name;

        Gender(int id, String name){
            this.id = id;
            this.name = name;
        }
    }

}
