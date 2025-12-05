
INSERT INTO services (name, description, duration_minutes, price, active)
VALUES
('Saç Kesimi', 'Standart erkek saç kesimi', 30, 150.00, TRUE),
('Sakal Tıraşı', 'Jilet ile sakal şekillendirme', 20, 80.00, TRUE),
('Saç Boyama', 'Profesyonel saç boyama işlemi', 90, 450.00, TRUE),
('Fön', 'Kısa veya uzun saç için fön işlemi', 25, 100.00, TRUE);


INSERT INTO employees (first_name, last_name, specialization, active)
VALUES
('Mehmet', 'Usta', 'Saç Kesimi, Sakal', TRUE),
('Ayşe', 'Güzellik', 'Saç Boyama, Fön', TRUE),
('Burak', 'Stilist', 'Fön, Şekillendirme', TRUE);


INSERT INTO customers (full_name, phone, email)
VALUES
('Ali Yılmaz', '0555 111 2233', 'ali@example.com'),
('Zeynep Demir', '0555 222 3344', 'zeynep@example.com'),
('Ahmet Kaya', '0555 333 4455', 'ahmet@example.com');


INSERT INTO appointments (customer_id, service_id, employee_id, start_time, duration_minutes, note, status)
VALUES
(1, 1, 1, '2025-12-05T10:00:00', 30, 'Makine ile kısaltma', 'APPROVED');

INSERT INTO appointments (customer_id, service_id, employee_id, start_time, duration_minutes, note, status)
VALUES
(2, 3, 2, '2025-12-05T13:00:00', 90, 'Küllü sarı ton', 'PENDING');


INSERT INTO appointments (customer_id, service_id, employee_id, start_time, duration_minutes, note, status)
VALUES
(3, 4, 3, '2025-12-05T15:30:00', 25, 'Acil işlem', 'COMPLETED');
