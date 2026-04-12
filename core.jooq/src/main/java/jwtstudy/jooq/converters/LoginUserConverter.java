package jwtstudy.jooq.converters;

import jwtstudy.jooq.jooq.tables.LoginUser;
import org.example.common.entity.login.User;
import org.jooq.Record;



public class LoginUserConverter {

        LoginUser lu = LoginUser.LOGIN_USER.as("lu");

        public User toModel(Record record) {
            if (record == null) {
                return null;
            }

            var r = record.into(lu);

            return User.builder()
                    .id(r.getId())
                    .username(r.getUsername())
                    .password(r.getPassword())
                    .kanaName(r.getKanaName())
                    .roleName(r.getRoleName())
                    .build();
        }
    }
