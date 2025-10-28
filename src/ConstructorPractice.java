import java.time.LocalDate;
import java.time.Period;

public class ConstructorPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Constructors
         */

        // ===== DEFAULT VS CUSTOM CONSTRUCTOR =====
        System.out.println("=== DEFAULT VS CUSTOM CONSTRUCTOR ===");

        // Demonstrasikan penggunaan default constructor
        SimpleClass obj1 = new SimpleClass();
        obj1.displayInfo();

        SimpleClass obj2 = new SimpleClass();
        obj2.name = "Modified Object";
        obj2.value = 100;
        obj2.displayInfo();

        System.out.println("✓ Default constructor membuat object dengan nilai default");

        // ===== CONSTRUCTOR OVERLOADING =====
        System.out.println("\n=== CONSTRUCTOR OVERLOADING ===");

        // Buat object Product menggunakan berbagai constructors
        System.out.println("\n--- Constructor 1: Full Parameters ---");
        Product p1 = new Product("P001", "Laptop Dell XPS",
                "High-performance laptop with Intel i7", 15000000, "Electronics", 10, "Dell Inc");
        p1.displayProductInfo();

        System.out.println("\n--- Constructor 2: Essential Parameters Only ---");
        Product p2 = new Product("P002", "Mouse Logitech", 250000);
        p2.displayProductInfo();

        System.out.println("\n--- Constructor 3: Copy Constructor ---");
        Product p3 = new Product(p1);
        p3.displayProductInfo();

        System.out.println("\n--- Constructor 4: Default Constructor ---");
        Product p4 = new Product();
        p4.displayProductInfo();

        // ===== KEYWORD THIS =====
        System.out.println("\n=== KEYWORD THIS ===");

        // Demonstrasikan berbagai penggunaan this
        System.out.println("\n--- Penggunaan THIS untuk menghindari name collision ---");
        Product p5 = new Product("P005", "Keyboard Mechanical", 1200000);
        System.out.println("✓ Constructor menggunakan 'this.name = name' untuk membedakan parameter dan instance variable");

        System.out.println("\n--- Penggunaan THIS untuk memanggil constructor lain ---");
        System.out.println("Constructor p2 memanggil constructor lain dengan this()");

        System.out.println("\n--- Penggunaan THIS untuk mereferensikan current object ---");
        p5.updateStock(5);
        p5.applyDiscount(10);

        // ===== CONSTRUCTOR CHAINING =====
        System.out.println("\n=== CONSTRUCTOR CHAINING ===");

        System.out.println("\n--- Employee dengan Constructor Chaining ---");
        Employee emp1 = new Employee("E001", "John", "Doe", "IT", "Software Engineer", 8000000);
        emp1.getEmployeeInfo();

        System.out.println("\n--- Constructor dengan Default Values ---");
        Employee emp2 = new Employee("E002", "Jane", "Smith");
        emp2.getEmployeeInfo();

        System.out.println("\n--- Constructor dengan Partial Parameters ---");
        Employee emp3 = new Employee("E003", "Bob", "Johnson", "HR");
        emp3.getEmployeeInfo();

        // ===== INITIALIZATION ORDER =====
        System.out.println("\n=== INITIALIZATION ORDER ===");

        System.out.println("\n--- Urutan Inisialisasi Object ---");
        System.out.println("Perhatikan urutan output berikut:");
        InitializationDemo demo = new InitializationDemo("Custom Value");

        System.out.println("\n✓ Urutan inisialisasi:");
        System.out.println("1. Instance variable initialization");
        System.out.println("2. Constructor execution");
    }
}

// ===== CLASS DEFINITIONS =====

// Class tanpa custom constructor (menggunakan default constructor)
class SimpleClass {
    String name = "Default Name";
    int value = 0;
    boolean active = false;

    // Tidak ada custom constructor, Java akan membuat default constructor

    public void displayInfo() {
        System.out.println("Name: " + name + ", Value: " + value + ", Active: " + active);
    }
}

// Class Product dengan constructor overloading
class Product {
    // Instance variables
    private String productId;
    private String name;
    private String description;
    private double price;
    private String category;
    private int inStock;
    private String supplier;

    // Constructor 1: Full parameters
    public Product(String productId, String name, String description,
                   double price, String category, int inStock, String supplier) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.inStock = inStock;
        this.supplier = supplier;
        System.out.println("✓ Product created with FULL parameters");
    }

    // Constructor 2: Essential parameters only
    public Product(String productId, String name, double price) {
        this(productId, name, "No description", price, "General", 0, "Unknown");
        System.out.println("✓ Product created with ESSENTIAL parameters");
    }

    // Constructor 3: Copy constructor
    public Product(Product other) {
        this(other.productId + "_COPY",
                other.name + " (Copy)",
                other.description,
                other.price,
                other.category,
                other.inStock,
                other.supplier);
        System.out.println("✓ Product created with COPY constructor");
    }

    // Constructor 4: Default constructor with default values
    public Product() {
        this("P000", "Unnamed Product", "No description", 0.0, "General", 0, "Unknown");
        System.out.println("✓ Product created with DEFAULT constructor");
    }

    // Methods
    public void displayProductInfo() {
        System.out.println("=== Product Information ===");
        System.out.println("ID         : " + productId);
        System.out.println("Name       : " + name);
        System.out.println("Description: " + description);
        System.out.println("Price      : Rp " + price);
        System.out.println("Category   : " + category);
        System.out.println("Stock      : " + inStock);
        System.out.println("Supplier   : " + supplier);
        System.out.println("Available  : " + (isAvailable() ? "Yes" : "No"));
    }

    public void updateStock(int quantity) {
        this.inStock += quantity;
        System.out.println("✓ Stock updated. New stock: " + this.inStock);
    }

    public void applyDiscount(double percentage) {
        double discount = this.price * (percentage / 100);
        this.price -= discount;
        System.out.println("✓ Discount applied. New price: Rp " + this.price);
    }

    public boolean isAvailable() {
        return this.inStock > 0;
    }
}

// Class Employee dengan constructor chaining
class Employee {
    // Instance variables
    private String employeeId;
    private String firstName;
    private String lastName;
    private String department;
    private String position;
    private double salary;
    private LocalDate hireDate;

    // Constructor 1: Full parameters (Master Constructor)
    public Employee(String employeeId, String firstName, String lastName,
                    String department, String position, double salary, LocalDate hireDate) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
        System.out.println("→ Master constructor called");
    }

    // Constructor 2: Tanpa hireDate (menggunakan tanggal hari ini)
    public Employee(String employeeId, String firstName, String lastName,
                    String department, String position, double salary) {
        this(employeeId, firstName, lastName, department, position, salary, LocalDate.now());
        System.out.println("→ Constructor without hireDate called");
    }

    // Constructor 3: Tanpa position dan salary (default values)
    public Employee(String employeeId, String firstName, String lastName, String department) {
        this(employeeId, firstName, lastName, department, "Staff", 5000000, LocalDate.now());
        System.out.println("→ Constructor with department only called");
    }

    // Constructor 4: Minimal parameters (nama saja)
    public Employee(String employeeId, String firstName, String lastName) {
        this(employeeId, firstName, lastName, "General", "Staff", 5000000, LocalDate.now());
        System.out.println("→ Constructor with name only called");
    }

    // Methods
    public String getFullName() {
        return firstName + " " + lastName;
    }

    public int calculateYearsOfService() {
        return Period.between(hireDate, LocalDate.now()).getYears();
    }

    public void getEmployeeInfo() {
        System.out.println("\n=== Employee Information ===");
        System.out.println("ID         : " + employeeId);
        System.out.println("Name       : " + getFullName());
        System.out.println("Department : " + department);
        System.out.println("Position   : " + position);
        System.out.println("Salary     : Rp " + salary);
        System.out.println("Hire Date  : " + hireDate);
        System.out.println("Years      : " + calculateYearsOfService() + " years");
    }

    public void giveRaise(double percentage) {
        double raise = salary * (percentage / 100);
        salary += raise;
        System.out.println("✓ Raise applied. New salary: Rp " + salary);
    }
}

// Class untuk demonstrasi urutan inisialisasi
class InitializationDemo {
    // Instance variable dengan initialization
    private String field1 = initField1();
    private String field2 = "Field 2 initialized";
    private String field3;

    // Method untuk inisialisasi field1
    private String initField1() {
        System.out.println("  [1] Instance variable field1 initialized");
        return "Field 1 initialized";
    }

    // Constructor
    public InitializationDemo(String param) {
        System.out.println("  [2] Constructor started");
        this.field3 = param;
        System.out.println("  [3] field3 set to: " + field3);
        System.out.println("  [4] Constructor finished");

        displayFields();
    }

    private void displayFields() {
        System.out.println("\n  Final values:");
        System.out.println("    field1: " + field1);
        System.out.println("    field2: " + field2);
        System.out.println("    field3: " + field3);
    }
}

