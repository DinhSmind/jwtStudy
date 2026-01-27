INSERT INTO tasks (summary ,description ,status ,priority) values ('Spring Bootを学ぶ' , 'TODOアプリを作る' , 'TODO', 'HIGH');
INSERT INTO tasks (summary ,description ,status ,priority) values ('SQLを勉強する' , 'MySQLを導入する' , 'DOING', 'MEDIUM');
INSERT INTO tasks (summary ,description ,status ,priority) values ('設計書を作る' , 'プログラム仕様書を作成してみる' , 'TODO', 'LOW');
INSERT INTO tasks (summary ,description ,status ,priority) values ('テストを実施してみる' , '試験項目書を作成する' , 'DONE', 'HIGH');
INSERT INTO LOGIN_USER (username, password, kana_name, role_name) values ('admin', '$2a$10$yGasF8feISsHAZTl88GBSOXNCIHglPax3oWp1NSAp7gqOGKw5/bpi', '管理者', 'ADMIN');
INSERT INTO LOGIN_USER (username, password, kana_name, role_name) values ('user', '$2a$10$ywYEMNfu/Xt5CTbNIMg0u.J3bUh08dKPY/tTmK4BdHRTul4MhiNva', '一般ユーザ', 'USER');