-- Schema and sample data for com.naveen.oop.jdbc.MergeTablesDemo (MySQL).
-- Usage: mysql -u <user> -p < sql/merge-tables.sql

CREATE DATABASE IF NOT EXISTS oop_demo;
USE oop_demo;

CREATE TABLE IF NOT EXISTS primarytable (
    mobile VARCHAR(15)  PRIMARY KEY,
    name   VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS secondarytable (
    mobile  VARCHAR(15)  PRIMARY KEY,
    address VARCHAR(255) NOT NULL
);

INSERT INTO primarytable (mobile, name) VALUES
    ('5550000001', 'Sample User One'),
    ('5550000002', 'Sample User Two'),
    ('5550000003', 'Sample User Three');

INSERT INTO secondarytable (mobile, address) VALUES
    ('5550000001', '1 Example Street'),
    ('5550000003', '3 Example Avenue'),
    ('5550000099', 'No matching contact');
