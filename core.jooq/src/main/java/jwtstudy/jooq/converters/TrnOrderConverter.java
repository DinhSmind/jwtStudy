package jwtstudy.jooq.converters;

import jwtstudy.jooq.jooq.tables.MstCustomer;
import jwtstudy.jooq.jooq.tables.MstProduct;
import jwtstudy.jooq.jooq.tables.TrnOrder;
import org.example.common.entity.Order;
import org.jooq.Record;

import static jwtstudy.jooq.jooq.Tables.*;

public class TrnOrderConverter {

    MstProduct mp = MST_PRODUCT.as("mp");
    TrnOrder to = TRN_ORDER.as("to");
    MstCustomer ct = MST_CUSTOMER.as("ct");

    public Order toModel(Record record){
        if(record == null){
            return null;
        }

        var o = record.into(to);

        return Order.builder()
                .orderId(o.getId())
                .productId(o.getProductId())
                .productName(record.into(mp).getName())
                .orderCount(o.getOderCount())
                .orderDate(o.getOrderDate())
                .acceptDate(o.getApceptDate())
                .customerId(o.getCustomerId())
                .customerName(record.into(ct).getCustomerName())
                .build();


    }

    public Order toDetail(Record record) {
        if(record == null){
            return null;
        }

        var o = record.into(to);

        return Order.builder()
                .orderId(o.getId())
                .productId(o.getProductId())
                .productName(record.into(mp).getName())
                .orderCount(o.getOderCount())
                .status(o.getStatus())
                .build();

    }
}
