package jwtstudy.jooq.converters;

import jwtstudy.jooq.jooq.tables.MstProduct;
import org.example.common.entity.Product;
import org.jooq.Record;

import static jwtstudy.jooq.jooq.Tables.MST_PRODUCT;

public class MstProductConverter {

    MstProduct mp = MST_PRODUCT.as("mp");


    public Product toModel (Record record){
        if (record == null){
            return null;
        }

        var p = record.into(mp);

        return Product.builder()
                .productId(p.getProductId())
                .name(p.getName())
                .price(p.getPrice())
                .properties(p.getProperties())
                .build();
    }

    public Product toDetail (Record record){
        if(record == null){
            return null;
        }
        var p = record.into(mp);

        return Product.builder()
                .productId(p.getProductId())
                .name(p.getName())
                .price(p.getPrice())
                .stock(p.getStock())
                .properties(p.getProperties())
                .build();
    }
}
