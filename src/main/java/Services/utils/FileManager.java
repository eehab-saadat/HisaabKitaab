package Services.utils;

import Models.*;
import java.io.*;
import java.util.ArrayList;

public class FileManager {
    private static final String FILE_PATH = "src/main/java/Storage/cache/";
    private static final String FILE_EXTENSION = ".cache";
    private static final String BILL_FILE = "bill";
    private static final String EMPLOYEE_FILE = "employee";
    private static final String PRODUCT_FILE = "product";
    private static final String VENDOR_FILE = "vendor";
    private static final String BRANCH_FILE = "branch";

    private static String getFilePath(String fileName) {
        return FILE_PATH + fileName + FILE_EXTENSION;
    }

    public static boolean saveBill(Bill bill) {
        ArrayList<Bill> bills = readBills();
        if (bills == null) {
            bills = new ArrayList<>();
        }
        bills.add(bill);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(getFilePath(BILL_FILE)))) {
            oos.writeObject(bills);
            return true;
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return false;
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
            return false;
        }
    }

    public static ArrayList<Bill> readBills() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(getFilePath(BILL_FILE)))) {
            return (ArrayList<Bill>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return new ArrayList<>();
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return new ArrayList<>();
        } catch (ClassNotFoundException e) {
            System.out.println("Error reading object: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static boolean saveEmployee(Employee employee) {
        ArrayList<Employee> employees = readEmployees();
        if (employees == null) {
            employees = new ArrayList<>();
        }
        employees.add(employee);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(getFilePath(EMPLOYEE_FILE)))) {
            oos.writeObject(employees);
            return true;
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return false;
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
            return false;
        }
    }

    public static ArrayList<Employee> readEmployees() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(getFilePath(EMPLOYEE_FILE)))) {
            return (ArrayList<Employee>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return new ArrayList<>();
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return new ArrayList<>();
        } catch (ClassNotFoundException e) {
            System.out.println("Error reading object: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static boolean saveProduct(Product product) {
        ArrayList<Product> products = readProducts();
        if (products == null) {
            products = new ArrayList<>();
        }
        products.add(product);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(getFilePath(PRODUCT_FILE)))) {
            oos.writeObject(products);
            return true;
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return false;
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
            return false;
        }
    }

    public static ArrayList<Product> readProducts() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(getFilePath(PRODUCT_FILE)))) {
            return (ArrayList<Product>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return new ArrayList<>();
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return new ArrayList<>();
        } catch (ClassNotFoundException e) {
            System.out.println("Error reading object: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static boolean saveVendor(Vendor vendor) {
        ArrayList<Vendor> vendors = readVendors();
        if (vendors == null) {
            vendors = new ArrayList<>();
        }
        vendors.add(vendor);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(getFilePath(VENDOR_FILE)))) {
            oos.writeObject(vendors);
            return true;
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return false;
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
            return false;
        }
    }

    public static ArrayList<Vendor> readVendors() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(getFilePath(VENDOR_FILE)))) {
            return (ArrayList<Vendor>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return new ArrayList<>();
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return new ArrayList<>();
        } catch (ClassNotFoundException e) {
            System.out.println("Error reading object: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static boolean saveBranch(Branch branch) {
        ArrayList<Branch> branches = readBranches();
        if (branches == null) {
            branches = new ArrayList<>();
        }
        branches.add(branch);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(getFilePath(BRANCH_FILE)))) {
            oos.writeObject(branches);
            return true;
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return false;
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
            return false;
        }
    }

    public static ArrayList<Branch> readBranches() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(getFilePath(BRANCH_FILE)))) {
            return (ArrayList<Branch>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return new ArrayList<>();
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return new ArrayList<>();
        } catch (ClassNotFoundException e) {
            System.out.println("Error reading object: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static <T> void serialize(ArrayList<T> obj, String filename) {
        try (ObjectOutputStream ois = new ObjectOutputStream(new FileOutputStream(getFilePath(filename)))) {
            ois.writeObject(obj);
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static void init() {
        serialize(new ArrayList<Bill>(), BILL_FILE);
        serialize(new ArrayList<Employee>(), EMPLOYEE_FILE);
        serialize(new ArrayList<Product>(), PRODUCT_FILE);
        serialize(new ArrayList<Vendor>(), VENDOR_FILE);
        serialize(new ArrayList<Branch>(), BRANCH_FILE);
    }

    public static void push() {
        ArrayList<Bill> bills = readBills();
        ArrayList<Employee> employees = readEmployees();
        ArrayList<Product> products = readProducts();
        ArrayList<Vendor> vendors = readVendors();
        ArrayList<Branch> branches = readBranches();

        if (bills != null && !bills.isEmpty()) {
            for (Employee employee : employees) {
                Services.EmployeeManager.addEmployee(employee);
            }
        }

        if (products != null && !bills.isEmpty()) {
            for (Product product : products) {
                Services.ProductManager.addProduct(product);
            }
        }

        if (vendors != null && !vendors.isEmpty()) {
            for (Vendor vendor: vendors) {
                Services.VendorManager.addVendor(vendor);
            }
        }

        if (branches != null && !branches.isEmpty()) {
            for (Branch branch : branches) {
                Services.BranchManager.addBranch(branch);
            }
        }

        init();
    }

    public static void main(String[] args) {
        init();
    }
}
