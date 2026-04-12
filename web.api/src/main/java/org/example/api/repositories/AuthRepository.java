package org.example.api.repositories;

import jwtstudy.jooq.jooq.tables.LoginUser;
import jwtstudy.jooq.jooq.tables.MstCustomer;
import org.example.common.entity.login.User;
import jwtstudy.jooq.converters.LoginUserConverter;
import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;

import java.util.Objects;

import static jwtstudy.jooq.jooq.Tables.LOGIN_USER;
import static jwtstudy.jooq.jooq.Tables.MST_CUSTOMER;

@Repository
public class AuthRepository {

    private final DSLContext jooq;
    private final LoginUser lu = LOGIN_USER.as("lu");
    private final MstCustomer mu = MST_CUSTOMER.as("mu");
    private final LoginUserConverter loginUserConverter= new LoginUserConverter();

    public AuthRepository(DSLContext jooq) {
        this.jooq = jooq;
    }

    public User findByUsername(String username) {
            return jooq.selectFrom(lu)
                    .where(lu.USERNAME.eq(username))
                    .fetchOptional()
                    .map(loginUserConverter::toModel)
                    .orElse(null);
    }

    public void register(User user) {

        Integer id = Objects.requireNonNull(jooq.insertInto(lu)
                        .set(lu.USERNAME, user.getUsername())
                        .set(lu.PASSWORD, user.getPassword())
                        .set(lu.KANA_NAME, user.getKanaName())
                        .set(lu.ROLE_NAME, "GUEST")
                        .returning(lu.ID)
                        .fetchOne())
                .getId();

        jooq.insertInto(mu)
                .set(mu.CUSTOMER_ID,id)
                .set(mu.CUSTOMER_NAME,user.getFullName())
                .set(mu.KANA_NAME,user.getKanaName())
                .execute();
    }

}
