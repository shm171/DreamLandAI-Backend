CREATE TABLE message (
                         id BIGINT PRIMARY KEY AUTO_INCREMENT,
                         conversation_id BIGINT NOT NULL,

                         role TINYINT NOT NULL
                             CHECK (role IN (0, 1, 2)),

                         content LONGTEXT,
                         metadata JSON,

                         created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

                         FOREIGN KEY (conversation_id) REFERENCES conversation(id)
                             ON DELETE CASCADE,

                         INDEX idx_conversation_message (conversation_id, id)
);