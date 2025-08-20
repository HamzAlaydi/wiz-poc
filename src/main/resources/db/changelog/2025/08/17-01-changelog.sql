-- liquibase formatted sql

-- changeset AbanoubSamuel:1755410690406-2
ALTER TABLE ai_model_config
    ADD is_active BOOLEAN;

-- changeset AbanoubSamuel:1755410690406-3
ALTER TABLE ai_model_config
    ALTER COLUMN is_active SET DEFAULT TRUE NOTNULL;