USE `property_management`;

INSERT INTO `bill` (`bill_no`, `user_id`, `house_id`, `bill_type`, `amount`, `status`, `bill_period`, `due_date`) VALUES
('20260401001', 1, 1, '水费', 45.50, 'unpaid', '2026-04', '2026-04-30'),
('20260401002', 1, 1, '电费', 180.00, 'unpaid', '2026-04', '2026-04-30'),
('20260401003', 1, 1, '物业费', 1200.00, 'unpaid', '2026-04', '2026-04-30'),
('20260401004', 1, 1, '燃气费', 72.00, 'unpaid', '2026-04', '2026-04-30');
