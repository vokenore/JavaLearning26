CREATE TABLE accounts (
    id BIGSERIAL PRIMARY KEY,
    balance NUMERIC(19, 2) NOT NULL,
    version BIGINT NOT NULL DEFAULT 0
);

CREATE TABLE transfers (
    id UUID PRIMARY KEY,
    debit_account_id BIGINT NOT NULL REFERENCES accounts(id),
    credit_account_id BIGINT NOT NULL REFERENCES accounts(id),
    amount NUMERIC(19, 2) NOT NULL,
    status VARCHAR(20) NOT NULL CHECK (status IN ('DONE', 'FAILED'))
);

CREATE INDEX idx_transfers_debit_account_id ON transfers(debit_account_id);
CREATE INDEX idx_transfers_credit_account_id ON transfers(credit_account_id);
