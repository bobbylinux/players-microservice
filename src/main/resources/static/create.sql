-- Eseguire la parte di amministrazione collegandosi a un database esistente
-- (ad esempio postgres), poi collegarsi al database players per le tabelle.

DO $$
BEGIN
    IF NOT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = 'players') THEN
        CREATE ROLE players LOGIN PASSWORD 'players';
    END IF;
END
$$;

-- In PostgreSQL gli identificatori non quotati vengono convertiti in minuscolo:
-- il database ha quindi come owner il ruolo "players".
CREATE DATABASE players OWNER players;

GRANT CONNECT ON DATABASE players TO players;


GRANT USAGE ON SCHEMA public TO players;


CREATE TABLE countries (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    iso_code        CHAR(2) NOT NULL,
    name            VARCHAR(100) NOT NULL,
    valid_from      DATE NOT NULL,
    valid_to        DATE,
    CONSTRAINT countries_valid_dates_chk
        CHECK (valid_to IS NULL OR valid_to >= valid_from),
    CONSTRAINT countries_iso_code_dates_uk
        UNIQUE (iso_code, valid_from)
);

CREATE TABLE players (
    id                          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    first_name                  VARCHAR(100) NOT NULL,
    last_name                   VARCHAR(100) NOT NULL,
    birthday                    DATE NOT NULL,
    death_date                  DATE,
    place_of_birth_country_id   BIGINT NOT NULL,
    main_hand                    varchar(20) NOT NULL,
    created                     TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated                     TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted                     TIMESTAMP WITH TIME ZONE,
    CONSTRAINT players_death_after_birth_chk
        CHECK (death_date IS NULL OR death_date >= birthday),
    CONSTRAINT players_country_fk
        FOREIGN KEY (place_of_birth_country_id) REFERENCES countries (id)
);

GRANT SELECT, INSERT, UPDATE, DELETE ON ALL TABLES IN SCHEMA public TO players;
GRANT USAGE, SELECT, UPDATE ON ALL SEQUENCES IN SCHEMA public TO players;
GRANT EXECUTE ON ALL FUNCTIONS IN SCHEMA public TO players;

ALTER DEFAULT PRIVILEGES IN SCHEMA public
    GRANT SELECT, INSERT, UPDATE, DELETE ON TABLES TO players;
ALTER DEFAULT PRIVILEGES IN SCHEMA public
    GRANT USAGE, SELECT, UPDATE ON SEQUENCES TO players;
ALTER DEFAULT PRIVILEGES IN SCHEMA public
    GRANT EXECUTE ON FUNCTIONS TO players;
