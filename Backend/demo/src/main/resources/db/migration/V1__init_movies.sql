CREATE EXTENSION IF NOT EXISTS btree_gist;

CREATE TABLE movies (
    id               UUID PRIMARY KEY,
    title            VARCHAR(200) NOT NULL,
    description      TEXT,
    duration_minutes INT          NOT NULL CHECK (duration_minutes > 0 AND duration_minutes <= 600),
    genre            VARCHAR(100) NOT NULL,
    age_rating       VARCHAR(20)  NOT NULL,
    trailer_url      VARCHAR(500),
    poster_url       VARCHAR(500),
    active           BOOLEAN      NOT NULL DEFAULT TRUE,
    created_at       TIMESTAMPTZ  NOT NULL,
    updated_at       TIMESTAMPTZ  NOT NULL
);

CREATE INDEX idx_movies_active_created_at ON movies (active, created_at DESC);