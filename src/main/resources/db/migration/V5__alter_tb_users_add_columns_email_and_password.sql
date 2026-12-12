ALTER TABLE tb_users
    ADD COLUMN email VARCHAR(100) NOT NULL,
    ADD COLUMN password VARCHAR(255) NOT NULL,
    ADD CONSTRAINT uk_email_tb_users UNIQUE (email);