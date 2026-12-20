CREATE TABLE merchant(
    id              UUID PRIMARY KEY,
    name            VARCHAR(255) NOT NULL,
    webhook_url     VARCHAR(1024),
    api_key_hash    VARCHAR(255) NOT NULL,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE account (
    id            UUID PRIMARY KEY,
    owner_id      UUID NOT NULL,          -- merchant_id или customer_id
    owner_type    VARCHAR(20) NOT NULL,   -- MERCHANT / CUSTOMER
    currency      CHAR(3) NOT NULL,       -- 'USD', 'EUR'
    created_at    TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (owner_id, owner_type, currency)
);

CREATE TABLE payment (
    id                UUID PRIMARY KEY,
    idempotency_key   VARCHAR(255) NOT NULL,
    merchant_id       UUID NOT NULL REFERENCES merchant(id),
    source_account_id UUID NOT NULL REFERENCES account(id),
    target_account_id UUID NOT NULL REFERENCES account(id),
    amount            NUMERIC(19,4) NOT NULL CHECK (amount > 0),
    currency          CHAR(3) NOT NULL,
    status            VARCHAR(20) NOT NULL,  -- PENDING/AUTHORIZED/CAPTURED/FAILED/REFUNDED
    failure_reason    VARCHAR(255),
    created_at        TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at        TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (merchant_id, idempotency_key)
);

CREATE TABLE ledger_entry (
    id            BIGSERIAL PRIMARY KEY,
    payment_id    UUID REFERENCES payment(id),
    account_id    UUID NOT NULL REFERENCES account(id),
    direction     VARCHAR(6) NOT NULL CHECK (direction IN ('DEBIT','CREDIT')),
    amount        NUMERIC(19,4) NOT NULL CHECK (amount > 0),
    currency      CHAR(3) NOT NULL,
    created_at    TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE INDEX idx_ledger_account ON ledger_entry(account_id, created_at);

CREATE TABLE webhook_delivery (
    id             BIGSERIAL PRIMARY KEY,
    payment_id     UUID NOT NULL REFERENCES payment(id),
    event_type     VARCHAR(50) NOT NULL,   -- 'payment.captured'
    payload        JSONB NOT NULL,
    status         VARCHAR(20) NOT NULL,   -- PENDING/SENT/FAILED
    attempts       INT NOT NULL DEFAULT 0,
    next_attempt_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    last_error     TEXT,
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE INDEX idx_webhook_due ON webhook_delivery(status, next_attempt_at);