package org.example.common.entity;

import lombok.*;

@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    private Integer productId;
    private String name;
    private Integer price;
    private Integer stock;
    private String properties;
}
