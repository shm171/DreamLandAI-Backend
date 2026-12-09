CREATE TABLE conversation (
                              id BIGINT PRIMARY KEY AUTO_INCREMENT,
                              account_id BIGINT NOT NULL,

                              title VARCHAR(255) NOT NULL DEFAULT '新对话',

                              created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
                              updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
                                  ON UPDATE CURRENT_TIMESTAMP,

                              FOREIGN KEY (account_id) REFERENCES account(id)
                                  ON DELETE CASCADE,

                              INDEX idx_account_updated (account_id, updated_at)
);