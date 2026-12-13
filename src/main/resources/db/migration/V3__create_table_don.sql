CREATE TABLE don (
    id UUID PRIMARY KEY,
    order_reference VARCHAR(255) NOT NULL UNIQUE,
    montant NUMERIC(12, 2) NOT NULL CHECK (montant > 0),
    monnaie VARCHAR(3) NOT NULL DEFAULT 'HTG',
    categorie VARCHAR(255) NOT NULL,
    nom_donneur VARCHAR(255),
    telephone_donneur VARCHAR(255),
    methode_paiement VARCHAR(50) NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    provider_transaction_id VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    completed_at TIMESTAMPTZ
);

CREATE INDEX idx_don_status ON don (status);
CREATE INDEX idx_don_created_at ON don (created_at);