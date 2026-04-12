package org.example.api.repositories;

import jwtstudy.jooq.converters.MstCustomerConverter;
import jwtstudy.jooq.jooq.tables.MstCustomer;
import org.example.common.entity.Customer;
import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;

import static jwtstudy.jooq.jooq.Tables.MST_CUSTOMER;

@Repository
public class CustomerRepository {

    private final DSLContext jooq;
    private final MstCustomer ct = MST_CUSTOMER.as("ct");
    private final MstCustomerConverter mstCustomerConverter = new MstCustomerConverter();


    public CustomerRepository(DSLContext jooq) {
        this.jooq = jooq;
    }


    public List<Customer> list() {
        return jooq.selectFrom(ct)
                .fetch()
                .map(mstCustomerConverter::toModel);
    }

    public Customer detail(Integer id) {
        return Objects.requireNonNull(jooq.selectFrom(ct)
                        .where(ct.CUSTOMER_ID.eq(id))
                        .fetchOne())
                .map(mstCustomerConverter :: toDetail);
    }

}
