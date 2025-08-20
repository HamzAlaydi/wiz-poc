-- liquibase formatted sql

-- changeset AbanoubSamuel:1755087154293-2
ALTER TABLE ai_models
    ADD CONSTRAINT uc_ai_models_model_name UNIQUE (model_name);

-- changeset AbanoubSamuel:1755087154293-3
ALTER TABLE public.use_case_group
    ADD CONSTRAINT uc_use_case_group_name UNIQUE (name);