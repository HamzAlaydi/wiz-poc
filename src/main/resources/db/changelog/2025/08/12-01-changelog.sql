-- liquibase formatted sql

-- changeset AbanoubSamuel:1754994738417-2
ALTER TABLE public.skills
    ADD created_at TIMESTAMP WITHOUT TIME ZONE;

-- changeset AbanoubSamuel:1754994738417-3
ALTER TABLE public.skills
    ALTER COLUMN created_at SET NOT NULL;

-- -- changeset AbanoubSamuel:1754994738417-1
-- ALTER TABLE ai_model_config
--     ALTER COLUMN created_at SET DATETIME DEFAULT NOW();