DROP SCHEMA IF EXISTS giftandgo CASCADE;

CREATE SCHEMA giftandgo;

SET SCHEMA giftandgo;

--
-- request table
--

CREATE SEQUENCE request_id;

CREATE TABLE request (
    id           INTEGER NOT NULL DEFAULT NEXT VALUE FOR request_id,
    uri          TEXT NOT NULL DEFAULT '',
    status_code  INTEGER NOT NULL DEFAULT 200,
    ip_address   VARCHAR(15) NOT NULL,
    country_code CHAR(2) NOT NULL DEFAULT '',
    provider     TEXT NOT NULL DEFAULT '',
    duration     BIGINT NOT NULL DEFAULT 0,
    created      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
);
