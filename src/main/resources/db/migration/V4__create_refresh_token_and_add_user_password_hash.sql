CREATE TABLE auth_refresh_tokens
(
    id         UUID                        NOT NULL,
    user_id    UUID                        NOT NULL,
    token_hash VARCHAR(64)                 NOT NULL,
    expires_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    revoked    BOOLEAN                     NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    used_at    TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_auth_refresh_tokens PRIMARY KEY (id)
);

ALTER TABLE users
    ADD password_hash VARCHAR(255);

UPDATE users
SET password_hash = ''
WHERE password_hash IS NULL;
ALTER TABLE users
    ALTER COLUMN password_hash SET NOT NULL;

ALTER TABLE auth_refresh_tokens
    ADD CONSTRAINT uc_auth_refresh_tokens_token_hash UNIQUE (token_hash);

CREATE UNIQUE INDEX idx_refresh_hash ON auth_refresh_tokens (token_hash);

ALTER TABLE auth_refresh_tokens
    ADD CONSTRAINT FK_AUTH_REFRESH_TOKENS_ON_USER FOREIGN KEY (user_id) REFERENCES users (id);

CREATE INDEX idx_refresh_user ON auth_refresh_tokens (user_id);

