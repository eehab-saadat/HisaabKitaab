import Models.*;
import Services.utils.FileManager;
import org.junit.jupiter.api.*;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class FileManagerTest {

    @BeforeEach
    void setUp() {
        FileManager.init();
    }

    @AfterAll
    static void tearDown() {
        FileManager.init();
    }

    @Test
    void saveBill_shouldSaveBillSuccessfully() {
        Bill bill = new Bill(1, 1, new HashMap<>());
        assertTrue(FileManager.saveBill(bill));
        ArrayList<Bill> bills = FileManager.readBills();
        assertEquals(1, bills.size());
        assertEquals(bill, bills.get(0));
    }

    @Test
    void readBills_shouldReturnEmptyListWhenNoBills() {
        ArrayList<Bill> bills = FileManager.readBills();
        assertNotNull(bills);
        assertTrue(bills.isEmpty());
    }

    @Test
    void saveEmployee_shouldSaveEmployeeSuccessfully() {
        Employee employee = new Employee(1, 1, "Employee A", "Address A", "42544", "username_a", "Password A", "sample@gmail.com", 100, 'B');
        assertTrue(FileManager.saveEmployee(employee));
        ArrayList<Employee> employees = FileManager.readEmployees();
        assertEquals(1, employees.size());
        assertEquals(employee, employees.get(0));
    }

    @Test
    void readEmployees_shouldReturnEmptyListWhenNoEmployees() {
        ArrayList<Employee> employees = FileManager.readEmployees();
        assertNotNull(employees);
        assertTrue(employees.isEmpty());
    }

    @Test
    void saveProduct_shouldSaveProductSuccessfully() {
        Product product = new Product(1, "Product A", "Category A", "Manufacturer A", "Vendor A", 100, 150);
        assertTrue(FileManager.saveProduct(product));
        ArrayList<Product> products = FileManager.readProducts();
        assertEquals(1, products.size());
        assertEquals(product, products.get(0));
    }

    @Test
    void readProducts_shouldReturnEmptyListWhenNoProducts() {
        ArrayList<Product> products = FileManager.readProducts();
        assertNotNull(products);
        assertTrue(products.isEmpty());
    }

    @Test
    void saveVendor_shouldSaveVendorSuccessfully() {
        Vendor vendor = new Vendor(1, "Vendor A", "Address A", "3124459");
        assertTrue(FileManager.saveVendor(vendor));
        ArrayList<Vendor> vendors = FileManager.readVendors();
        assertEquals(1, vendors.size());
        assertEquals(vendor, vendors.get(0));
    }

    @Test
    void readVendors_shouldReturnEmptyListWhenNoVendors() {
        ArrayList<Vendor> vendors = FileManager.readVendors();
        assertNotNull(vendors);
        assertTrue(vendors.isEmpty());
    }

    @Test
    void saveBranch_shouldSaveBranchSuccessfully() {
        Branch branch = new Branch(1, "Branch A");
        assertTrue(FileManager.saveBranch(branch));
        ArrayList<Branch> branches = FileManager.readBranches();
        assertEquals(1, branches.size());
        assertEquals(branch, branches.get(0));
    }

    @Test
    void readBranches_shouldReturnEmptyListWhenNoBranches() {
        ArrayList<Branch> branches = FileManager.readBranches();
        assertNotNull(branches);
        assertTrue(branches.isEmpty());
    }
}