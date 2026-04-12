package org.example.common.form.product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class AddForm {
    private Integer productId;
    private String name;
    private Integer price;
    private Integer stock;
    private String properties;

}


