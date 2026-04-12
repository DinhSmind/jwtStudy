package org.example.common.entity;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Purchase {

    private Integer purchaseId;
    private String purchaseDate;
    private String productName;
    private Integer productId;
    private String operatorUserId;
    private Status status;

    public enum Status{
        beforeRecept(0,"受付前"),
        underConfirm(1,"確認中"),
        purchased(2,"発注済み");

        @Getter
        private final int id;
        @Getter
        private final String name;

        Status(int id, String name){
            this.id = id;
            this.name = name;
        }

    }

}
