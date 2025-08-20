-- liquibase formatted sql

-- changeset AbanoubSamuel:ai-model-config-add-url
ALTER TABLE public.ai_model_config
    ADD COLUMN IF NOT EXISTS url TEXT;