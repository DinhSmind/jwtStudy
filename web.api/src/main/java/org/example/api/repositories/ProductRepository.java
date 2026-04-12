package org.example.api.repositories;

import jwtstudy.jooq.converters.MstProductConverter;
import jwtstudy.jooq.jooq.tables.MstProduct;
import jwtstudy.jooq.jooq.tables.TrnOrder;
import jwtstudy.jooq.jooq.tables.TrnPurchase;
import org.example.common.dto.product.SearchDTO;
import org.example.common.entity.Product;
import org.example.common.form.product.AddForm;
import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;

import java.util.List;

import static jwtstudy.jooq.jooq.Tables.*;

@Repository
public class ProductRepository {

    private final DSLContext jooq;
    private final MstProduct mp = MST_PRODUCT.as("mp");
    private final TrnOrder to = TRN_ORDER.as("to");
    private final TrnPurchase tp = TRN_PURCHASE.as("tp");
    private final  MstProductConverter productConverter = new MstProductConverter();

    public ProductRepository(DSLContext jooq){ this.jooq = jooq;};

    public List<Product> productList(){
        return jooq.selectFrom(mp)
                .fetch()
                .map(productConverter::toModel);
    }

    public Product getDetail(Integer id) {
        return jooq.select()
                .from(mp)
                .where(mp.PRODUCT_ID.eq(id))
                .fetchOne(productConverter::toDetail);
    }

    public Product getProduct(Integer id){
        return jooq.selectFrom(mp)
                .where(mp.PRODUCT_ID.eq(id))
                .fetchOne(productConverter::toModel);
    }


    public void addProduct(AddForm form) {

        jooq.insertInto(mp)
            .set(mp.NAME, form.getName())
            .set(mp.PRICE, form.getPrice())
            .set(mp.PROPERTIES, form.getProperties())
            .set(mp.STOCK,form.getStock())
            .execute();
    }


    public List<Product> search(SearchDTO dto) {
        return jooq.selectFrom(mp)
                .where(mp.NAME.eq(dto.getName()))
                .fetch()
                .map(productConverter::toModel);
    }

    public void delete(Integer id) {
        jooq.deleteFrom(mp)
                .where(mp.PRODUCT_ID.eq(id))
                .execute();
    }

    public void edit(AddForm form) {
        jooq.update(mp)
                .set(mp.NAME,form.getName())
                .set(mp.PRICE,form.getPrice())
                .set(mp.PROPERTIES,form.getProperties())
                .where(mp.PRODUCT_ID.eq(form.getProductId()))
                .execute();

    }
}
