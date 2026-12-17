PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS categories (
    category_id INTEGER PRIMARY KEY AUTOINCREMENT,
    category_name TEXT NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS incidents (
    incident_id INTEGER PRIMARY KEY AUTOINCREMENT,
    title TEXT NOT NULL,
    category_id INTEGER,
    severity TEXT NOT NULL,
    affected_asset TEXT NOT NULL,
    status TEXT NOT NULL,
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

-- Seed initial attack categories
INSERT OR IGNORE INTO categories (category_name) VALUES 
('Phishing'), ('Malware'), ('DDoS'), ('SQL Injection'), ('Unauthorized Access');
