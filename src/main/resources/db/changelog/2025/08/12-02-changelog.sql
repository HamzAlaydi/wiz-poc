-- liquibase formatted sql
-- changeset AbanoubSamuel:1754902933474-5
CREATE TABLE use_case_group (
                                id BIGSERIAL PRIMARY KEY,
                                name VARCHAR(255) NOT NULL,
                                description TEXT,
                                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
-- changeset AbanoubSamuel:1754902933474-6
ALTER TABLE use_cases
    ADD COLUMN group_id BIGINT,
    ADD CONSTRAINT fk_use_case_group
        FOREIGN KEY (group_id) REFERENCES use_case_group(id)
            ON DELETE SET NULL;