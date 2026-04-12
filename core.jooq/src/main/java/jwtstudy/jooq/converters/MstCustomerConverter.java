package jwtstudy.jooq.converters;

import jwtstudy.jooq.jooq.tables.MstCustomer;
import org.example.common.entity.Customer;
import org.jooq.Record;

import static jwtstudy.jooq.jooq.Tables.MST_CUSTOMER;

public class MstCustomerConverter {

    MstCustomer ct = MST_CUSTOMER.as("ct");

    public Customer toModel(Record record){
        if (record == null){
            return null;
        }

        var c = record.into(ct);

        return Customer.builder()
                .id(c.getCustomerId())
                .name(c.getCustomerName())
                .genderCode(c.getGender())
                .age(c.getAge()).build();
    }

    public Customer toDetail(Record record){
        if(record == null){
            return null;
        }

        var c = record.into(ct);

        return Customer.builder()
                .id(c.getCustomerId())
                .name(c.getCustomerName())
                .email(c.getEmail())
                .genderCode(c.getGender())
                .age(c.getAge())
                .zipcode(c.getZipcode())
                .address1(c.getAddress_1())
                .address2(c.getAddress_2())
                .email(c.getEmail())
                .telephone(c.getTelephone()).build();
    }
}
