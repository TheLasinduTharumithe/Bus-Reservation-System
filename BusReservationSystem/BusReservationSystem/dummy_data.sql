-- This script populates the database with sample data for testing.
-- Make sure you have already run schema.sql to create the tables.

-- Select the database to use
USE bus_reservation_db;

-- Clear existing data to prevent duplicates when re-running the script
DELETE FROM reservations;
DELETE FROM customers;
DELETE FROM buses;

-- Reset auto-increment counters for clean IDs
ALTER TABLE customers AUTO_INCREMENT = 1;
ALTER TABLE buses AUTO_INCREMENT = 1;
ALTER TABLE reservations AUTO_INCREMENT = 1;


-- --- Insert Sample Customers ---
INSERT INTO customers (customer_name, mobile_number, email, city, age) VALUES
                                                                           ('John Doe', '0771234567', 'john.doe@email.com', 'Colombo', 30),
                                                                           ('Jane Smith', '0717654321', 'jane.smith@email.com', 'Kandy', 25),
                                                                           ('Peter Jones', '0761122334', 'peter.jones@email.com', 'Galle', 45),
                                                                           ('Mary Garcia', '0723344556', 'mary.garcia@email.com', 'Matara', 28);


-- --- Insert Sample Buses ---
INSERT INTO buses (bus_number, total_seats, start_point, end_point, start_time, fare) VALUES
                                                                                          ('NC-3456', 48, 'Colombo', 'Kandy', '08:30:00', 550.00),
                                                                                          ('ND-9876', 52, 'Colombo', 'Galle', '09:00:00', 600.00),
                                                                                          ('NA-1122', 48, 'Kandy', 'Colombo', '14:00:00', 550.00),
                                                                                          ('SP-5555', 50, 'Colombo', 'Matara', '07:00:00', 750.50);


-- --- Insert Sample Reservations ---
-- These inserts use the IDs from the customers and buses created above.
-- (e.g., customer_id=1 refers to John Doe, bus_id=2 refers to the Colombo-Galle bus)
INSERT INTO reservations (customer_id, bus_id, seat_number, reservation_date, status) VALUES
                                                                                          (1, 2, 5, CURDATE(), 'CONFIRMED'),
                                                                                          (2, 1, 12, CURDATE(), 'CONFIRMED'),
                                                                                          (3, 4, 22, CURDATE(), 'CONFIRMED'),
                                                                                          (1, 3, 10, DATE_SUB(CURDATE(), INTERVAL 2 DAY), 'CANCELLED');
-- In dummy_data.sql, add this line with the others
INSERT INTO buses (bus_number, total_seats, start_point, end_point, start_time, fare) VALUES
    ('SP-5555', 50, 'Colombo', 'Matara', '07:00:00', 750.50);