CREATE TABLE provider (
    id          UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    full_name   VARCHAR(255)        NOT NULL,
    email       VARCHAR(255) UNIQUE NOT NULL,
    password_hash VARCHAR(255)      NOT NULL,
    role        VARCHAR(50)         NOT NULL DEFAULT 'PROVIDER',
    status      VARCHAR(50)         NOT NULL DEFAULT 'PENDING_CHECK',
    created_at  TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT now()
);

CREATE TABLE background_check (
    id                   UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    provider_id          UUID UNIQUE NOT NULL REFERENCES provider(id),
    checkr_candidate_id  VARCHAR(255),
    checkr_report_id     VARCHAR(255),
    result               VARCHAR(50),
    initiated_at         TIMESTAMP WITH TIME ZONE,
    completed_at         TIMESTAMP WITH TIME ZONE
);
