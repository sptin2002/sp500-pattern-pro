-- Runs on startup if spring.jpa.hibernate.ddl-auto = update
INSERT INTO users (email, name, password, email_verified) VALUES 
('demo@sp500pro.hk', 'Demo User', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', true)
ON CONFLICT DO NOTHING;