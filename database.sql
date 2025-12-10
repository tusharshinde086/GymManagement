CREATE DATABASE gymdb;

USE gymdb;

CREATE TABLE members (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    age INT,
    membership VARCHAR(50)
);

INSERT INTO members (name, age, membership) VALUES
('John Doe', 28, 'Gold'),
('Sarah Lee', 32, 'Silver'),
('Mark Smith', 22, 'Bronze');

SELECT * FROM members;
