CREATE DATABASE IF NOT EXISTS parking_db;
USE parking_db;

CREATE TABLE IF NOT EXISTS tickets (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    plate VARCHAR(20) NOT NULL,
    vehicletype ENUM('CAR', 'BIKE', 'TRUCK', 'OTHER') NOT NULL,
    entrytime DATETIME(6),
    exittime DATETIME(6),
    status ENUM('OPEN', 'CLOSED') NOT NULL,
    amount DECIMAL(38, 2)
);
