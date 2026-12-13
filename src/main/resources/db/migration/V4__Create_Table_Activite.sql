CREATE TABLE activite (
    id UUID PRIMARY KEY,
    titre VARCHAR(255) NOT NULL,
    description TEXT,
    maitre_ceremonie VARCHAR(255),
    lieu VARCHAR(255),
    debut TIMESTAMPTZ NOT NULL,
    fin TIMESTAMPTZ NOT NULL,
    recurring BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE INDEX idx_activite_debut ON activite (debut);