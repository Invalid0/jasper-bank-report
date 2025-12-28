INSERT INTO bank_transaction
(account_number, transaction_type, description, amount, balance_after, channel, reference_id, transaction_date)
VALUES
-- Opening balance credit
('ACC1001', 'CREDIT', 'Opening Balance', 50000.00, 50000.00, 'SYSTEM', 'REF001', DATE_SUB(NOW(), INTERVAL 30 DAY)),

-- Day 29
('ACC1001', 'DEBIT', 'ATM Withdrawal', 2000.00, 48000.00, 'ATM', 'REF002', DATE_SUB(NOW(), INTERVAL 29 DAY)),
('ACC1001', 'DEBIT', 'Grocery Store', 1500.00, 46500.00, 'POS', 'REF003', DATE_SUB(NOW(), INTERVAL 29 DAY)),

-- Day 28
('ACC1001', 'CREDIT', 'Salary Credit', 30000.00, 76500.00, 'NEFT', 'REF004', DATE_SUB(NOW(), INTERVAL 28 DAY)),

-- Day 27
('ACC1001', 'DEBIT', 'Electricity Bill', 2200.00, 74300.00, 'UPI', 'REF005', DATE_SUB(NOW(), INTERVAL 27 DAY)),

-- Day 26
('ACC1001', 'DEBIT', 'Restaurant Payment', 1800.00, 72500.00, 'UPI', 'REF006', DATE_SUB(NOW(), INTERVAL 26 DAY)),

-- Day 25
('ACC1001', 'CREDIT', 'Refund from Amazon', 2500.00, 75000.00, 'UPI', 'REF007', DATE_SUB(NOW(), INTERVAL 25 DAY)),

-- Day 24
('ACC1001', 'DEBIT', 'Fuel Station', 3200.00, 71800.00, 'CARD', 'REF008', DATE_SUB(NOW(), INTERVAL 24 DAY)),

-- Day 23
('ACC1001', 'DEBIT', 'Internet Bill', 1200.00, 70600.00, 'UPI', 'REF009', DATE_SUB(NOW(), INTERVAL 23 DAY)),

-- Day 22
('ACC1001', 'CREDIT', 'Freelance Payment', 10000.00, 80600.00, 'IMPS', 'REF010', DATE_SUB(NOW(), INTERVAL 22 DAY)),

-- Day 21
('ACC1001', 'DEBIT', 'Movie Tickets', 800.00, 79800.00, 'UPI', 'REF011', DATE_SUB(NOW(), INTERVAL 21 DAY)),

-- Day 20
('ACC1001', 'DEBIT', 'Food Delivery', 950.00, 78850.00, 'UPI', 'REF012', DATE_SUB(NOW(), INTERVAL 20 DAY)),

-- Day 19
('ACC1001', 'CREDIT', 'Interest Credit', 600.00, 79450.00, 'SYSTEM', 'REF013', DATE_SUB(NOW(), INTERVAL 19 DAY)),

-- Day 18
('ACC1001', 'DEBIT', 'Mobile Recharge', 499.00, 78951.00, 'UPI', 'REF014', DATE_SUB(NOW(), INTERVAL 18 DAY)),

-- Day 17
('ACC1001', 'DEBIT', 'Shopping Mall', 3500.00, 75451.00, 'CARD', 'REF015', DATE_SUB(NOW(), INTERVAL 17 DAY)),

-- Day 16
('ACC1001', 'CREDIT', 'Cash Deposit', 5000.00, 80451.00, 'CASH', 'REF016', DATE_SUB(NOW(), INTERVAL 16 DAY)),

-- Day 15
('ACC1001', 'DEBIT', 'Cab Ride', 650.00, 79801.00, 'UPI', 'REF017', DATE_SUB(NOW(), INTERVAL 15 DAY)),

-- Day 14
('ACC1001', 'DEBIT', 'Online Subscription', 999.00, 78802.00, 'CARD', 'REF018', DATE_SUB(NOW(), INTERVAL 14 DAY)),

-- Day 13
('ACC1001', 'CREDIT', 'Bonus Credit', 8000.00, 86802.00, 'NEFT', 'REF019', DATE_SUB(NOW(), INTERVAL 13 DAY)),

-- Day 12
('ACC1001', 'DEBIT', 'Insurance Premium', 4000.00, 82802.00, 'NEFT', 'REF020', DATE_SUB(NOW(), INTERVAL 12 DAY)),

-- Day 11
('ACC1001', 'DEBIT', 'Pharmacy', 1200.00, 81602.00, 'UPI', 'REF021', DATE_SUB(NOW(), INTERVAL 11 DAY)),

-- Day 10
('ACC1001', 'CREDIT', 'Stock Dividend', 1500.00, 83102.00, 'SYSTEM', 'REF022', DATE_SUB(NOW(), INTERVAL 10 DAY)),

-- Day 9
('ACC1001', 'DEBIT', 'Coffee Shop', 350.00, 82752.00, 'UPI', 'REF023', DATE_SUB(NOW(), INTERVAL 9 DAY)),

-- Day 8
('ACC1001', 'DEBIT', 'Gym Membership', 2500.00, 80252.00, 'CARD', 'REF024', DATE_SUB(NOW(), INTERVAL 8 DAY)),

-- Day 7
('ACC1001', 'CREDIT', 'Friend Transfer', 3000.00, 83252.00, 'UPI', 'REF025', DATE_SUB(NOW(), INTERVAL 7 DAY)),

-- Day 6
('ACC1001', 'DEBIT', 'Restaurant', 2200.00, 81052.00, 'UPI', 'REF026', DATE_SUB(NOW(), INTERVAL 6 DAY)),

-- Day 5
('ACC1001', 'DEBIT', 'E-commerce Purchase', 4500.00, 76552.00, 'CARD', 'REF027', DATE_SUB(NOW(), INTERVAL 5 DAY)),

-- Day 4
('ACC1001', 'CREDIT', 'Cashback', 750.00, 77302.00, 'SYSTEM', 'REF028', DATE_SUB(NOW(), INTERVAL 4 DAY)),

-- Day 3
('ACC1001', 'DEBIT', 'Fuel', 2800.00, 74502.00, 'CARD', 'REF029', DATE_SUB(NOW(), INTERVAL 3 DAY)),

-- Day 2
('ACC1001', 'DEBIT', 'Utility Bill', 1900.00, 72602.00, 'UPI', 'REF030', DATE_SUB(NOW(), INTERVAL 2 DAY)),

-- Day 1
('ACC1001', 'CREDIT', 'Interest Credit', 500.00, 73102.00, 'SYSTEM', 'REF031', DATE_SUB(NOW(), INTERVAL 1 DAY));
