-- Adding Branches
INSERT INTO Branch (address) VALUES ('Lahore, Pakistan');
INSERT INTO Branch (address) VALUES ('Karachi, Pakistan');

-- Adding Employees
INSERT INTO Employee (branch_id, name, address, phone, username, password, email, salary, type)
VALUES (1, 'Eehab Saadat', 'AWT Phase 2', '03011042544',
        'eehab_saadat', 'Password_123', 'eehba.saadat@gmail.com',
        3500, 'B');
INSERT INTO Employee (branch_id, name, address, phone, username, password, email, salary, type)
VALUES (1, 'Fayyez Farrukh', 'Johar Town', '03011042544',
        'fayyez_farrukh', 'Password_123', 'fayyez2056@gmail.com',
        3500, 'C');
INSERT INTO Employee (branch_id, name, address, phone, username, password, email, salary, type)
VALUES (2, 'Huzyefah', 'DHA', '03011042544',
        'huzyefah69', 'Password_123', 'huzyefahplayboi@gmail.com',
        3500, 'D');

-- Adding Manufacturers
INSERT INTO Manufacturer (name, address, email)
VALUES ('Samsung', 'Korea', 'sales@samsung.sk');
INSERT INTO Manufacturer (name, address, email)
VALUES ('Apple', 'USA', 'sales@apple.us');

-- Adding Product Category
INSERT INTO ProductCategory (name) VALUES ('Mobiles');

-- Adding Products
INSERT INTO Product (name, category_id, manufacturer_id, cost_price, selling_price)
VALUES ('Galaxy S21', 1, 1, 800, 1000);
INSERT INTO Product (name, category_id, manufacturer_id, cost_price, selling_price)
VALUES ('iPhone 12', 1, 2, 900, 1200);

-- Adding Vendors
INSERT INTO Vendor (name, address, phone)
VALUES ('Samsung', 'Korea', '1234567890');
INSERT INTO Vendor (name, address, phone)
VALUES ('Apple', 'USA', '0987654321');

-- Adding Products To Vendors
INSERT INTO ProductVendor (product_id, vendor_id)
VALUES (1, 1);
INSERT INTO ProductVendor (product_id, vendor_id)
VALUES (2, 2);

-- Adding Bills
INSERT INTO Bill (employee_id, total_price, discount, date)

-- SELECT Queries
SELECT * FROM Product;
SELECT * FROM Vendor;
SELECT * FROM ProductVendor;
SELECT * FROM Manufacturer;
SELECT * FROM ProductCategory;
SELECT * FROM Employee;
SELECT * FROM Branch;

-- DROP TABLE Queries
DROP TABLE IF EXISTS ProductVendor;
DROP TABLE IF EXISTS Product;
DROP TABLE IF EXISTS Vendor;
DROP TABLE IF EXISTS Manufacturer;
DROP TABLE IF EXISTS ProductCategory;
DROP TABLE IF EXISTS Employee;
DROP TABLE IF EXISTS Branch;
DROP TABLE IF EXISTS Bill;
DROP TABLE IF EXISTS ProductInventory;
DROP TABLE IF EXISTS ProductSale;

UPDATE Employee SET is_deleted = FALSE WHERE employee_id = 1;