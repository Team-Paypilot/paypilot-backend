CREATE TABLE auth_accounts (
    id UUID PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    enabled BOOLEAN NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE TABLE auth_account_roles (
    account_id UUID NOT NULL,
    role VARCHAR(255) NOT NULL,
    CONSTRAINT fk_auth_account_roles_account
        FOREIGN KEY (account_id)
        REFERENCES auth_accounts (id)
        ON DELETE CASCADE
);
