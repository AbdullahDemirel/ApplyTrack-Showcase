-- Excerpt: interview table from the V3 Flyway migration.
CREATE TABLE interviews (
    id uuid PRIMARY KEY,
    application_id uuid NOT NULL,
    starts_at timestamptz NOT NULL,
    duration_minutes integer NOT NULL DEFAULT 60,
    kind varchar(20) NOT NULL,
    location varchar(500),
    notes text,
    created_at timestamptz NOT NULL DEFAULT now(),
    CONSTRAINT fk_interviews_application FOREIGN KEY (application_id)
        REFERENCES applications(id) ON DELETE CASCADE,
    CONSTRAINT ck_interviews_duration CHECK (duration_minutes BETWEEN 1 AND 1440),
    CONSTRAINT ck_interviews_kind CHECK (kind IN ('PHONE', 'VIDEO', 'ONSITE', 'OTHER'))
);
CREATE INDEX ix_interviews_application_time ON interviews(application_id, starts_at);
