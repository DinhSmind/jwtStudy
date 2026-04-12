package org.example.api.repositories;

import jwtstudy.jooq.converters.TrnOrderConverter;
import jwtstudy.jooq.jooq.tables.*;
import org.example.common.entity.Order;
import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import static jwtstudy.jooq.jooq.Tables.*;
import static jwtstudy.jooq.jooq.Tables.TRN_PURCHASE;

@Repository
public class OrderRepository {

    private final DSLContext jooq;
    private final MstProduct mp = MST_PRODUCT.as("mp");
    private final TrnOrder to = TRN_ORDER.as("to");
    private final TrnPurchase tp = TRN_PURCHASE.as("tp");
    private final MstCustomer ct = MST_CUSTOMER.as("ct");
    private final TrnOrderConverter trnOrderConverter = new TrnOrderConverter();

    public OrderRepository(DSLContext jooq) {
        this.jooq = jooq;
    }

    public List<Order> list() {
        return jooq.select()
                .from(to)
                .leftJoin(mp).on(to.PRODUCT_ID.eq(mp.PRODUCT_ID))
                .leftJoin(ct).on(to.CUSTOMER_ID.eq(ct.CUSTOMER_ID))
                .fetch()
                .map(trnOrderConverter::toModel);
    }

    public Order getDetail(Integer id) {
        return Objects.requireNonNull(jooq.select()
                        .from(to)
                        .leftJoin(mp).on(to.PRODUCT_ID.eq(mp.PRODUCT_ID))
                        .where(to.ID.eq(id))
                        .fetchOne())
                .map(trnOrderConverter::toDetail);
    }

    public void updateWithoutAccept(Integer id, Integer statusId) {
            jooq.update(to)
                    .set(to.STATUS, statusId)
                    .where(to.ID.eq(id))
                    .execute();
    }

    public void updateWithAccept(Integer id, Integer statusId , Integer newStock, Integer productId) {
        jooq.update(to)
                .set(to.STATUS, statusId)
                .set(to.APCEPT_DATE,LocalDate.now())
                .where(to.ID.eq(id))
                .execute();

        jooq.update(mp)
                .set(mp.STOCK,newStock)
                .where(mp.PRODUCT_ID.eq(productId))
                .execute();
    }
}
