-- liquibase formatted sql

ALTER TABLE use_cases
    ADD CONSTRAINT uq_group_usecase UNIQUE (group_id, use_case_id);