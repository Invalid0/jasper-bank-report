CREATE TABLE bank_transaction (
                                  id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                  account_number VARCHAR(20) NOT NULL,
                                  transaction_type VARCHAR(20) NOT NULL,
                                  description VARCHAR(255),
                                  amount DECIMAL(12,2) NOT NULL,
                                  balance_after DECIMAL(12,2) NOT NULL,
                                  channel VARCHAR(30),
                                  reference_id VARCHAR(50),
                                  transaction_date DATETIME NOT NULL
);
