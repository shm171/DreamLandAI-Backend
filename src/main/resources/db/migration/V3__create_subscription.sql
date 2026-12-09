CREATE TABLE subscription (
                              account_id BIGINT PRIMARY KEY,

                              plan TINYINT NOT NULL DEFAULT 0
                                  CHECK (plan IN (0, 1, 2)),

                              monthly_quota BIGINT NOT NULL DEFAULT 0
                                  CHECK (monthly_quota >= 0),

                              monthly_used BIGINT NOT NULL DEFAULT 0
                                  CHECK (monthly_used >= 0),

                              five_hour_quota BIGINT NOT NULL DEFAULT 0
                                  CHECK (five_hour_quota >= 0),

                              five_hour_used BIGINT NOT NULL DEFAULT 0
                                  CHECK (five_hour_used >= 0),

                              expires_at DATETIME,
                              monthly_reset_at DATETIME,
                              five_hour_reset_at DATETIME,

                              FOREIGN KEY (account_id) REFERENCES account(id)
                                  ON DELETE CASCADE
);