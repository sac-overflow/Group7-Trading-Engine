-- data.sql
INSERT INTO security_master (symbol, name, type, tick_size, lot_size) VALUES
('AAPL', 'Apple Inc.', 'EQUITY', 0.01, 1),
('GOOGL', 'Alphabet Inc.', 'EQUITY', 0.01, 1),
('MSFT', 'Microsoft Corporation', 'EQUITY', 0.01, 1),
('AMZN', 'Amazon.com Inc.', 'EQUITY', 0.01, 1),
('NVDA', 'NVIDIA Corporation', 'EQUITY', 0.01, 1),
('TSLA', 'Tesla Inc.', 'EQUITY', 0.01, 1),
('META', 'Meta Platforms Inc.', 'EQUITY', 0.01, 1),
('JPM', 'JPMorgan Chase & Co.', 'EQUITY', 0.01, 1),
('V', 'Visa Inc.', 'EQUITY', 0.01, 1),
('US10Y', '10-Year US Treasury', 'BOND', 0.0078125, 1000);

INSERT INTO customer_master (customer_id, name, account_type, status) VALUES
('CUST001', 'Acme Capital Partners', 'INSTITUTIONAL', 'ACTIVE'),
('CUST002', 'Beta Investments LLC', 'INSTITUTIONAL', 'ACTIVE'),
('CUST003', 'Gamma Fund Advisors', 'INSTITUTIONAL', 'ACTIVE'),
('CUST004', 'Delta Retail Brokerage', 'RETAIL', 'ACTIVE'),
('CUST005', 'Epsilon Asset Management', 'INSTITUTIONAL', 'ACTIVE'),
('CUST006', 'Zeta Wealth Services', 'RETAIL', 'ACTIVE'),
('CUST007', 'Omega Trading Corp', 'INSTITUTIONAL', 'ACTIVE'),
('CUST008', 'Sigma Hedge Fund', 'INSTITUTIONAL', 'ACTIVE'),
('CUST009', 'Theta Advisory Group', 'RETAIL', 'ACTIVE'),
('CUST010', 'Iota Securities Ltd', 'INSTITUTIONAL', 'SUSPENDED');
