CREATE TABLE profile (
                         account_id BIGINT PRIMARY KEY,
                         nickname VARCHAR(50) NOT NULL,
                         FOREIGN KEY (account_id) REFERENCES account(id)
                             ON DELETE CASCADE
);