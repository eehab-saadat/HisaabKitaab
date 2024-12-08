-- Branch Table
CREATE TABLE Branch (
    branch_id INTEGER PRIMARY KEY AUTOINCREMENT,
    address VARCHAR(50) NOT NULL,
    created_at DATETIME DEFAULT (CURRENT_TIMESTAMP),
    is_deleted BOOLEAN DEFAULT FALSE
);

-- Employee Table
CREATE TABLE Employee (
    employee_id INTEGER PRIMARY KEY AUTOINCREMENT,
    branch_id INTEGER NOT NULL,
    name VARCHAR(15) NOT NULL,
    address VARCHAR(50) NOT NULL,
    phone TEXT CHECK (phone GLOB '[0-9]*'),
    username VARCHAR(10) NOT NULL CHECK (username NOT LIKE '% %'),
    password VARCHAR(20) NOT NULL DEFAULT 'Password_123',
    email VARCHAR(20) NOT NULL CHECK (email LIKE '%_@__%.__%'),
    salary INT DEFAULT 0,
    type CHAR(1) CHECK (type IN ('B', 'C', 'D')),
    created_at DATETIME DEFAULT (CURRENT_TIMESTAMP),
    is_deleted BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (branch_id) REFERENCES Branch(branch_id)
);

-- ProductCategory Table
CREATE TABLE ProductCategory (
    category_id INTEGER PRIMARY KEY AUTOINCREMENT,
    name VARCHAR(15) NOT NULL,
    created_at DATETIME DEFAULT (CURRENT_TIMESTAMP),
    is_deleted BOOLEAN DEFAULT FALSE
);

-- Vendor Table
CREATE TABLE Vendor (
    vendor_id INTEGER PRIMARY KEY AUTOINCREMENT,
    address VARCHAR(50) NOT NULL,
    name VARCHAR(50) NOT NULL,
    phone TEXT NOT NULL CHECK (phone GLOB '[0-9]*'),
    created_at DATETIME DEFAULT (CURRENT_TIMESTAMP),
    is_deleted BOOLEAN DEFAULT FALSE
);

-- Manufacturer Table
CREATE TABLE Manufacturer (
    manufacturer_id INTEGER PRIMARY KEY AUTOINCREMENT,
    name VARCHAR(50) NOT NULL,
    address VARCHAR(50),
    email VARCHAR(20) NOT NULL CHECK (email LIKE '%_@__%.__%'),
    created_at DATETIME DEFAULT (CURRENT_TIMESTAMP),
    is_deleted BOOLEAN DEFAULT FALSE
);

-- Product Table
CREATE TABLE Product (
    product_id INTEGER PRIMARY KEY AUTOINCREMENT,
    name VARCHAR(50) NOT NULL,
    category_id INTEGER,
    manufacturer_id INTEGER,
    cost_price DECIMAL(10,2) NOT NULL,
    selling_price DECIMAL(10,2) NOT NULL,
    created_at DATETIME DEFAULT (CURRENT_TIMESTAMP),
    is_deleted BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (category_id) REFERENCES ProductCategory(category_id),
    FOREIGN KEY (manufacturer_id) REFERENCES Manufacturer(manufacturer_id)
);
-- ProductVendor Table
CREATE TABLE ProductVendor (
    product_id INTEGER NOT NULL,
    vendor_id INTEGER NOT NULL,
    PRIMARY KEY (product_id, vendor_id),
    FOREIGN KEY (product_id) REFERENCES Product(product_id),
    FOREIGN KEY (vendor_id) REFERENCES Vendor(vendor_id)
);

-- ProductInventory Table
CREATE TABLE ProductInventory (
    branch_id INTEGER NOT NULL,
    product_id INTEGER NOT NULL,
    stocked_units INT DEFAULT 0,
    PRIMARY KEY (branch_id, product_id),
    FOREIGN KEY (branch_id) REFERENCES Branch(branch_id),
    FOREIGN KEY (product_id) REFERENCES Product(product_id)
);

-- Bill Table
CREATE TABLE Bill (
    bill_id INTEGER PRIMARY KEY AUTOINCREMENT,
    cashier_id INTEGER NOT NULL,
    generated_at DATETIME DEFAULT (CURRENT_TIMESTAMP),
    FOREIGN KEY (cashier_id) REFERENCES Employee(employee_id),
    is_deleted BOOLEAN DEFAULT FALSE
);

-- ProductSale Table
CREATE TABLE ProductSale (
    sale_id INTEGER PRIMARY KEY AUTOINCREMENT,
    done_at DATETIME DEFAULT (CURRENT_TIMESTAMP),
    product_id INTEGER NOT NULL,
    branch_id INTEGER NOT NULL,
    units_sold INTEGER DEFAULT 0,
    bill_id INTEGER NOT NULL,
    FOREIGN KEY (product_id) REFERENCES Product(product_id),
    FOREIGN KEY (branch_id) REFERENCES Branch(branch_id),
    FOREIGN KEY (bill_id) REFERENCES Bill(bill_id)
);

-- Trigger to update ProductInventory after a sale
CREATE TRIGGER UpdateInventoryAfterSale
    AFTER INSERT ON ProductSale
BEGIN
    UPDATE ProductInventory
    SET stocked_units = stocked_units - NEW.units_sold
    WHERE branch_id = NEW.branch_id AND product_id = NEW.product_id;
END;