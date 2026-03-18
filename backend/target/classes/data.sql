CREATE DATABASE IF NOT EXISTS asset_management_db;
USE asset_management_db;

-- Initial Users
INSERT INTO users (username, password, role, full_name) VALUES 
('admin', 'admin123', 'ADMIN', 'System Administrator'),
('client1', 'client123', 'CLIENT', 'John Doe'),
('client2', 'client123', 'CLIENT', 'Jane Smith');

-- Initial Departments
INSERT INTO departments (name) VALUES 
('IT Department'),
('Health Department'),
('Education Department');

-- Initial Assets
INSERT INTO assets (asset_id, asset_name, client_id, client_name, area, status, department_id) VALUES 
('AST001', 'Laptop - Dell Latitude', 'client1', 'John Doe', 'Floor 2, Room 204', 'Good', 1),
('AST002', 'Medical Scanner', 'client2', 'Jane Smith', 'Block A, Lab 1', 'Under Maintenance', 2);
