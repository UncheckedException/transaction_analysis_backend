CREATE TABLE normalized_transactions (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    bank_name VARCHAR(100) NOT NULL,
    transaction_date TIMESTAMP NOT NULL,
    narration TEXT NOT NULL,
    amount DECIMAL(15,2) NOT NULL,
    type VARCHAR(20) NOT NULL,
    category VARCHAR(100) DEFAULT NULL,
    reference_number VARCHAR(100) DEFAULT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
