public class StaticVsinstancePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Static vs Instance
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * perbedaan static dan instance members, kapan menggunakan masing-masing.
         */

        // ===== STATIC VARIABLES DEMO =====
        System.out.println("=== STATIC VARIABLES DEMO ===");

        // Latihan 1: Static variables sebagai shared data
        System.out.println("App Name: " + Counter.APP_NAME);
        System.out.println("Global Count awal: " + Counter.getGlobalCount());

        // Buat beberapa object dari class yang memiliki static counter
        Counter counter1 = new Counter("Counter-A");
        Counter counter2 = new Counter("Counter-B");
        Counter counter3 = new Counter("Counter-C");

        // Tunjukkan bahwa static variable di-share oleh semua object
        System.out.println("\nSetelah membuat 3 object:");
        System.out.println("Global Count: " + Counter.getGlobalCount());

        System.out.println("\nIncrement instance counters:");
        counter1.incrementInstance();
        counter1.incrementInstance();
        counter2.incrementInstance();

        System.out.println("\nMenampilkan info masing-masing counter:");
        counter1.displayCounterInfo();
        counter2.displayCounterInfo();
        counter3.displayCounterInfo();

        System.out.println("\nGlobal Count (shared): " + Counter.getGlobalCount());

        // ===== STATIC METHODS DEMO =====
        System.out.println("\n=== STATIC METHODS DEMO ===");

        // Latihan 2: Static methods sebagai utility functions
        Counter.displayAppInfo();

        System.out.println("\nMenggunakan MathUtils (static utility class):");
        System.out.println("PI = " + MathUtils.PI);
        System.out.println("E = " + MathUtils.E);

        double radius = 7;
        System.out.println("\nLuas lingkaran (r=" + radius + "): " +
                MathUtils.calculateCircleArea(radius));

        double distance = MathUtils.calculateDistance(0, 0, 3, 4);
        System.out.println("Jarak dari (0,0) ke (3,4): " + distance);

        int num = 17;
        System.out.println("\nApakah " + num + " bilangan prima? " + MathUtils.isPrime(num));

        int n = 5;
        System.out.println(n + "! = " + MathUtils.factorial(n));

        System.out.println("2^10 = " + MathUtils.power(2, 10));

        // ===== STATIC VS INSTANCE COMPARISON =====
        System.out.println("\n=== STATIC VS INSTANCE COMPARISON ===");

        // Latihan 3: Perbandingan langsung static vs instance
        System.out.println("\nSTATIC:");
        System.out.println("- Dipanggil dengan ClassName.methodName()");
        System.out.println("- Tidak butuh object");
        System.out.println("- Shared oleh semua instances");
        System.out.println("Contoh: Counter.getGlobalCount() = " + Counter.getGlobalCount());

        System.out.println("\nINSTANCE:");
        System.out.println("- Dipanggil dengan objectName.methodName()");
        System.out.println("- Butuh object terlebih dahulu");
        System.out.println("- Setiap instance punya data sendiri");
        System.out.println("Contoh: counter1.getInstanceCount() = " + counter1.getInstanceCount());

        // ===== STATIC INITIALIZATION =====
        System.out.println("\n=== STATIC INITIALIZATION ===");

        // Latihan 4: Static initialization blocks
        System.out.println("\nMembuat DatabaseConnection pertama kali:");
        DatabaseConnection conn1 = DatabaseConnection.getConnection();

        System.out.println("\nMembuat DatabaseConnection kedua:");
        DatabaseConnection conn2 = DatabaseConnection.getConnection();

        System.out.println("\nActive connections: " +
                DatabaseConnection.getActiveConnectionCount());

        conn1.connect();
        conn1.executeQuery("SELECT * FROM users");

        conn2.connect();
        conn2.executeQuery("SELECT * FROM products");

        System.out.println("\nClosing all connections:");
        DatabaseConnection.closeAllConnections();

        // ===== BEST PRACTICES =====
        System.out.println("\n=== BEST PRACTICES ===");

        // Latihan 5: Kapan menggunakan static vs instance
        System.out.println("\n*** Gunakan STATIC untuk: ***");
        System.out.println("1. Constants:");
        System.out.println("   final double PI = " + MathUtils.PI);

        System.out.println("\n2. Utility methods:");
        System.out.println("   MathUtils.calculateCircleArea(5) = " +
                MathUtils.calculateCircleArea(5));

        System.out.println("\n3. Counters/Global state:");
        System.out.println("   Total students: " + Student.getTotalStudents());

        System.out.println("\n*** Gunakan INSTANCE untuk: ***");
        System.out.println("4. Object-specific data:");

        Student.setUniversityName("Universitas Indonesia");
        Student student1 = new Student("S001", "Andi", "Computer Science", 3.75);
        Student student2 = new Student("S002", "Budi", "Mathematics", 3.50);
        Student student3 = new Student("S003", "Citra", "Physics", 3.90);

        System.out.println("\nUniversity (static, shared): " + Student.getUniversityName());
        System.out.println("Total students (static): " + Student.getTotalStudents());

        System.out.println("\nStudent data (instance, unique):");
        student1.displayStudentInfo();
        student2.displayStudentInfo();
        student3.displayStudentInfo();

        System.out.println("\n✅ KESIMPULAN:");
        System.out.println("- Static: untuk data/method yang di-share semua object");
        System.out.println("- Instance: untuk data/method yang unik per object");
    }
}

// ===== CLASS DEFINITIONS =====

// Implementasikan class Counter dengan static dan instance counters
class Counter {
    // Static variables
    private static int globalCount = 0;
    public static final String APP_NAME = "Counter Application v1.0";

    // Instance variables
    private int instanceCount;
    private String counterName;

    // Static initialization block
    static {
        System.out.println("*** Static initialization block executed ***");
        System.out.println("Initializing Counter class...");
        globalCount = 0;
        System.out.println("Global count set to 0");
    }

    // Constructor
    public Counter(String counterName) {
        this.counterName = counterName;
        this.instanceCount = 0;
        globalCount++; // Increment static counter
        System.out.println("Counter created: " + counterName +
                " (Global count: " + globalCount + ")");
    }

    // Static methods
    public static int getGlobalCount() {
        return globalCount;
    }

    public static void resetGlobalCount() {
        globalCount = 0;
        System.out.println("Global count reset to 0");
    }

    public static void displayAppInfo() {
        System.out.println("=== " + APP_NAME + " ===");
        System.out.println("Total counters created: " + globalCount);
    }

    // Instance methods
    public int getInstanceCount() {
        return instanceCount;
    }

    public void incrementInstance() {
        instanceCount++;
        System.out.println(counterName + " incremented to " + instanceCount);
    }

    public void displayCounterInfo() {
        System.out.println(counterName + " - Instance: " + instanceCount +
                ", Global: " + globalCount);
    }
}

// Implementasikan class MathUtils dengan static utility methods
class MathUtils {
    // Constants
    public static final double PI = 3.14159265359;
    public static final double E = 2.71828182846;

    // Private constructor (utility class tidak boleh diinstansiasi)
    private MathUtils() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    // Static utility methods
    public static double calculateCircleArea(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Radius cannot be negative");
        }
        return PI * radius * radius;
    }

    public static double calculateDistance(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static boolean isPrime(int number) {
        if (number <= 1) return false;
        if (number <= 3) return true;
        if (number % 2 == 0 || number % 3 == 0) return false;

        for (int i = 5; i * i <= number; i += 6) {
            if (number % i == 0 || number % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    public static int factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial undefined for negative numbers");
        }
        if (n == 0 || n == 1) return 1;

        int result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static double power(double base, int exponent) {
        if (exponent == 0) return 1;
        if (exponent < 0) {
            base = 1 / base;
            exponent = -exponent;
        }

        double result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }
}

// Implementasikan class DatabaseConnection dengan static connection pool
class DatabaseConnection {
    // Static variables untuk connection pool
    private static int maxConnections = 5;
    private static int activeConnections = 0;
    private static boolean isInitialized = false;
    private static int connectionCounter = 0;

    // Instance variables
    private String connectionId;
    private boolean isConnected;
    private String database;

    // Static initialization
    static {
        System.out.println("\n*** DatabaseConnection Static Block ***");
        System.out.println("Initializing connection pool...");
        System.out.println("Max connections: " + maxConnections);
        isInitialized = true;
        System.out.println("Connection pool ready!");
    }

    // Private constructor
    private DatabaseConnection() {
        this.connectionId = "CONN-" + (++connectionCounter);
        this.isConnected = false;
        this.database = "default_db";
        activeConnections++;
    }

    // Static methods untuk connection management
    public static DatabaseConnection getConnection() {
        if (!isInitialized) {
            throw new IllegalStateException("Connection pool not initialized");
        }

        if (activeConnections >= maxConnections) {
            System.out.println("⚠️ Max connections reached. Cannot create new connection.");
            return null;
        }

        DatabaseConnection conn = new DatabaseConnection();
        System.out.println("✅ Connection created: " + conn.connectionId);
        return conn;
    }

    public static void closeAllConnections() {
        System.out.println("Closing all " + activeConnections + " connections...");
        activeConnections = 0;
        System.out.println("✅ All connections closed.");
    }

    public static int getActiveConnectionCount() {
        return activeConnections;
    }

    // Instance methods
    public void connect() {
        if (isConnected) {
            System.out.println(connectionId + " already connected.");
            return;
        }
        isConnected = true;
        System.out.println("✅ " + connectionId + " connected to " + database);
    }

    public void disconnect() {
        if (!isConnected) {
            System.out.println(connectionId + " not connected.");
            return;
        }
        isConnected = false;
        System.out.println("✅ " + connectionId + " disconnected.");
    }

    public void executeQuery(String query) {
        if (!isConnected) {
            System.out.println("❌ " + connectionId + " not connected. Cannot execute query.");
            return;
        }
        System.out.println("⚙️ " + connectionId + " executing: " + query);
    }
}

// Implementasikan class Student dengan mixed static/instance
class Student {
    // Static variables
    private static String universityName = "Unknown University";
    private static int totalStudents = 0;

    // Instance variables
    private String studentId;
    private String name;
    private String major;
    private double gpa;

    // Constructor
    public Student(String studentId, String name, String major, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.major = major;
        this.gpa = gpa;
        totalStudents++; // Increment static counter
    }

    // Static methods
    public static int getTotalStudents() {
        return totalStudents;
    }

    public static void setUniversityName(String name) {
        universityName = name;
        System.out.println("University name set to: " + name);
    }

    public static String getUniversityName() {
        return universityName;
    }

    // Instance methods
    public void updateGPA(double newGPA) {
        if (newGPA < 0 || newGPA > 4.0) {
            System.out.println("❌ Invalid GPA. Must be between 0 and 4.0");
            return;
        }
        this.gpa = newGPA;
        System.out.println("✅ GPA updated for " + name + ": " + gpa);
    }

    public void displayStudentInfo() {
        System.out.println("  " + studentId + " - " + name + " (" + major + ") - GPA: " + gpa +
                (isHonorStudent() ? " [HONOR]" : ""));
    }

    public boolean isHonorStudent() {
        return gpa >= 3.5;
    }
}