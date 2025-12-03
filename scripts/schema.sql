--
-- request table
--

CREATE SEQUENCE request_id;

CREATE TABLE request (
    id           SERIAL PRIMARY KEY,
    uri          TEXT NOT NULL DEFAULT '',
    status_code  INTEGER NOT NULL DEFAULT 200,
    ip_address   VARCHAR(15) NOT NULL,
    country_code CHAR(2) NOT NULL DEFAULT '',
    provider     TEXT NOT NULL DEFAULT '',
    duration     BIGINT NOT NULL DEFAULT 0,
    created      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
