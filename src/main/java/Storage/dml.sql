INSERT INTO Manufacturer (name, address, email)
VALUES ('Samsung', 'Korea', 'sales@samsung.sk');
INSERT INTO Manufacturer (name, address, email)
VALUES ('Apple', 'USA', 'sales@apple.us');

INSERT INTO ProductCategory (name) VALUES ('Mobiles');

INSERT INTO Product (name, category_id, manufacturer_id, cost_price, selling_price)
VALUES ('Galaxy S21', 1, 1, 800, 1000);

INSERT INTO Product (name, category_id, manufacturer_id, cost_price, selling_price)
VALUES ('iPhone 12', 1, 2, 900, 1200);

INSERT INTO Vendor (name, address, phone)
VALUES ('Samsung', 'Korea', '1234567890');

INSERT INTO Vendor (name, address, phone)
VALUES ('Apple', 'USA', '0987654321');

INSERT INTO ProductVendor (product_id, vendor_id)
VALUES (1, 1);

INSERT INTO ProductVendor (product_id, vendor_id)
VALUES (2, 2);

SELECT * FROM Vendor
ORDER BY vendor_id DESC
LIMIT 1;

SELECT * FROM Product;
SELECT * FROM Vendor;

INSERT INTO Branch (address) VALUES ('Lahore, Pakistan');
INSERT INTO Branch (address) VALUES ('Karachi, Pakistan');

INSERT INTO Employee (branch_id, name, address, phone, username, password, email, salary, type)
VALUES (1, 'Eehab Saadat', 'AWT Phase 2', '03011042544',
        'eehab_saadat', 'Password_123', 'eehba.saadat@gmail.com',
        3500, 'D');

INSERT INTO Employee (branch_id, name, address, phone, username, password, email, salary, type)
VALUES (1, 'Huzyefah Saqib', 'Paragon City', '03134749918',
        'huzyefah', 'Password_123', 'huzyefahsaqib13@gmail.com',
        3500, 'C');

INSERT INTO Employee (branch_id, name, address, phone, username, password, email, salary, type)
VALUES (1, 'Huzyefah Saqib', 'Paragon City', '03134749918',
        'huzyefah', 'Password_123', 'huzyefahsaqib13@gmail.com',
        3500, 'C'), (1, 'H1', 'Paragon City', '03134749918', 'huzyefah', 'Password_123', 'hh@gmail.com', 3500, 'C'), (1, 'H2', 'Paragon City', '03134749918', 'huzyefah', 'Password_123', 'hh@gmail.com', 3500, 'C');