-- 1) Create option_contract table
CREATE TABLE option_contract (
    id BIGSERIAL PRIMARY KEY,
    symbol VARCHAR(16) NOT NULL,
    expiration DATE NOT NULL,
    strike NUMERIC(10,2) NOT NULL,
    option_type VARCHAR(4) NOT NULL, -- CALL / PUT
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT uk_option_contract_identity UNIQUE (symbol, expiration, strike, option_type)
);

-- Optional index (matches your JPA @Index)
CREATE INDEX ix_option_contract_symbol_exp ON option_contract(symbol, expiration);


-- 2) Reset watchlist_item to the new shape (since you said reset is OK)
DROP TABLE IF EXISTS watchlist_item;

CREATE TABLE watchlist_item (
     id BIGSERIAL PRIMARY KEY,
     watchlist_id BIGINT NOT NULL REFERENCES watchlist(id) ON DELETE CASCADE,
     contract_id BIGINT NOT NULL REFERENCES option_contract(id) ON DELETE RESTRICT,
     created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
     CONSTRAINT uk_watchlist_item_watchlist_contract UNIQUE (watchlist_id, contract_id)
);

CREATE INDEX idx_watchlist_item_watchlist_id ON watchlist_item(watchlist_id);
CREATE INDEX idx_watchlist_item_contract_id ON watchlist_item(contract_id);
