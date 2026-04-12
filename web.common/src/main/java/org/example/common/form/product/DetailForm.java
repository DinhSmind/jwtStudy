package org.example.common.form.product;

import lombok.Data;

@Data
public class DetailForm {
    private Integer productId;
    private String name;
    private Integer price;
    private Integer stock;
    private String properties;
}
