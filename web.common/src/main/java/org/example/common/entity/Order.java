package org.example.common.entity;

import lombok.*;

import java.time.LocalDate;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private Integer orderId;
    private Integer productId;
    private String productName;
    private Integer orderCount;
    private Integer customerId;
    private String customerName;
    private LocalDate orderDate;
    private LocalDate acceptDate;
    private Integer acceptedUserId;
    private Integer status;

    public enum Status{
        preReceipt(0,"受付前"),
        receipt(1,"注文受け中"),
        processing(2,"確認中"),
        accept(3,"確認済み");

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
