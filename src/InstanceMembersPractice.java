import java.util.Random;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class InstanceMembersPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Instance Variables & Methods
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * instance variables, instance methods, dan perbedaannya dengan static.
         */

        // ===== INSTANCE VARIABLES BASICS =====
        System.out.println("=== INSTANCE VARIABLES BASICS ===");

        // Latihan 1: Memahami instance variables
        // Buat 3 object BankAccount dengan data berbeda
        BankAccount account1 = new BankAccount("ACC001", "Budi Santoso", 5000000, "Savings");
        BankAccount account2 = new BankAccount("ACC002", "Siti Aminah", 10000000, "Checking");
        BankAccount account3 = new BankAccount("ACC003", "Ahmad Hidayat", 2500000, "Savings");

        // Tampilkan saldo masing-masing account
        System.out.println("\nSaldo Awal:");
        account1.displayBalance();
        account2.displayBalance();
        account3.displayBalance();

        // Lakukan transaksi pada masing-masing account
        System.out.println("\nMelakukan Transaksi:");
        account1.deposit(1000000);
        account2.withdraw(2000000);
        account3.deposit(500000);

        // Tunjukkan bahwa perubahan pada satu object tidak mempengaruhi yang lain
        System.out.println("\nSaldo Setelah Transaksi:");
        account1.displayBalance();
        account2.displayBalance();
        account3.displayBalance();

        // ===== INSTANCE METHODS ADVANCED =====
        System.out.println("\n=== INSTANCE METHODS ADVANCED ===");

        // Demonstrasikan berbagai jenis instance methods
        System.out.println("\nMenghitung Bunga:");
        double interest1 = account1.calculateInterest(0.05); // 5% interest
        System.out.println("Bunga untuk " + account1.accountHolderName + ": Rp " + interest1);

        System.out.println("\nMengecek Status Penarikan:");
        System.out.println(account2.accountHolderName + " dapat menarik Rp 15000000? " +
                account2.canWithdraw(15000000));
        System.out.println(account2.accountHolderName + " dapat menarik Rp 5000000? " +
                account2.canWithdraw(5000000));

        System.out.println("\nStatus Account:");
        System.out.println(account1.getAccountStatus());
        System.out.println(account3.getAccountStatus());

        // ===== METHOD INTERACTION =====
        System.out.println("\n=== METHOD INTERACTION ===");

        // Implementasikan method chaining dan interaction
        System.out.println("\nMenggunakan Method Chaining:");
        BankAccount account4 = new BankAccount("ACC004", "Rina Wijaya", 3000000);
        account4.getAccountInfo();

        // Deactivate dan activate account
        account4.deactivateAccount();
        account4.deposit(500000); // Akan gagal karena non-aktif
        account4.activateAccount();
        account4.deposit(500000); // Akan berhasil

        // ===== OBJECT COLLABORATION =====
        System.out.println("\n=== OBJECT COLLABORATION ===");

        // Implementasikan transfer uang antar account
        System.out.println("\nTransfer Antar Account:");
        account1.printStatement();
        account2.printStatement();

        System.out.println("\nMelakukan transfer Rp 1500000 dari " +
                account1.accountHolderName + " ke " + account2.accountHolderName);
        account1.transfer(account2, 1500000);

        System.out.println("\nSetelah Transfer:");
        account1.printStatement();
        account2.printStatement();

        // ===== CUSTOMER WITH MULTIPLE ACCOUNTS =====
        System.out.println("\n=== CUSTOMER WITH MULTIPLE ACCOUNTS ===");

        Customer customer1 = new Customer("CUST001", "Diana Putri", "081234567890", "diana@email.com");
        customer1.addAccount(account1);
        customer1.addAccount(account4);

        customer1.displayCustomerInfo();
        System.out.println("Total Saldo: Rp " + customer1.getTotalBalance());
    }
}

// ===== CLASS DEFINITIONS =====

// Implementasikan class BankAccount
class BankAccount {
    // Instance variables
    String accountNumber;
    String accountHolderName;
    double balance;
    String accountType;
    boolean isActive;
    Transaction[] transactionHistory;
    int transactionCount;

    // Constructor(s)
    // Constructor lengkap
    public BankAccount(String accountNumber, String accountHolderName, double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.accountType = accountType;
        this.isActive = true;
        this.transactionHistory = new Transaction[100]; // Max 100 transactions
        this.transactionCount = 0;
        addTransaction("OPEN", balance, "Account opened");
    }

    // Constructor dengan default account type
    public BankAccount(String accountNumber, String accountHolderName, double balance) {
        this(accountNumber, accountHolderName, balance, "Savings");
    }

    // Constructor minimal
    public BankAccount(String accountNumber, String accountHolderName) {
        this(accountNumber, accountHolderName, 0, "Savings");
    }

    // Instance methods untuk account operations
    public void deposit(double amount) {
        if (!isActive) {
            System.out.println("ERROR: Account tidak aktif. Tidak dapat melakukan deposit.");
            return;
        }

        if (amount <= 0) {
            System.out.println("ERROR: Jumlah deposit harus lebih dari 0.");
            return;
        }

        balance += amount;
        addTransaction("DEPOSIT", amount, "Deposit ke account");
        System.out.println("Deposit berhasil. Saldo baru: Rp " + balance);
    }

    public boolean withdraw(double amount) {
        if (!isActive) {
            System.out.println("ERROR: Account tidak aktif. Tidak dapat melakukan penarikan.");
            return false;
        }

        if (amount <= 0) {
            System.out.println("ERROR: Jumlah penarikan harus lebih dari 0.");
            return false;
        }

        if (!canWithdraw(amount)) {
            System.out.println("ERROR: Saldo tidak cukup untuk penarikan Rp " + amount);
            return false;
        }

        balance -= amount;
        addTransaction("WITHDRAW", amount, "Penarikan dari account");
        System.out.println("Penarikan berhasil. Saldo baru: Rp " + balance);
        return true;
    }

    public boolean transfer(BankAccount target, double amount) {
        if (!isActive) {
            System.out.println("ERROR: Account pengirim tidak aktif.");
            return false;
        }

        if (!target.isActive) {
            System.out.println("ERROR: Account penerima tidak aktif.");
            return false;
        }

        if (amount <= 0) {
            System.out.println("ERROR: Jumlah transfer harus lebih dari 0.");
            return false;
        }

        if (!canWithdraw(amount)) {
            System.out.println("ERROR: Saldo tidak cukup untuk transfer Rp " + amount);
            return false;
        }

        // Lakukan transfer
        balance -= amount;
        target.balance += amount;

        // Record transactions
        addTransaction("TRANSFER_OUT", amount, "Transfer ke " + target.accountNumber);
        target.addTransaction("TRANSFER_IN", amount, "Transfer dari " + accountNumber);

        System.out.println("Transfer berhasil!");
        return true;
    }

    public double getBalance() {
        return balance;
    }

    public void getAccountInfo() {
        System.out.println("\n=== INFORMASI ACCOUNT ===");
        System.out.println("Nomor Account: " + accountNumber);
        System.out.println("Pemegang: " + accountHolderName);
        System.out.println("Tipe: " + accountType);
        System.out.println("Saldo: Rp " + balance);
        System.out.println("Status: " + (isActive ? "Aktif" : "Non-Aktif"));
    }

    public void activateAccount() {
        if (isActive) {
            System.out.println("Account sudah aktif.");
            return;
        }
        isActive = true;
        System.out.println("Account " + accountNumber + " telah diaktifkan.");
    }

    public void deactivateAccount() {
        if (!isActive) {
            System.out.println("Account sudah non-aktif.");
            return;
        }
        isActive = false;
        System.out.println("Account " + accountNumber + " telah dinonaktifkan.");
    }

    // Instance methods untuk business logic
    public double calculateInterest(double rate) {
        if (rate < 0 || rate > 1) {
            System.out.println("ERROR: Rate harus antara 0 dan 1.");
            return 0;
        }
        return balance * rate;
    }

    public boolean canWithdraw(double amount) {
        return balance >= amount && isActive;
    }

    public String getAccountStatus() {
        String status = "Account " + accountNumber + " (" + accountHolderName + ") - ";
        status += accountType + " - Saldo: Rp " + balance + " - ";
        status += isActive ? "AKTIF" : "NON-AKTIF";
        return status;
    }

    // Instance methods untuk formatting/display
    public void displayBalance() {
        System.out.println(accountHolderName + " (" + accountNumber + "): Rp " + balance);
    }

    public void printStatement() {
        System.out.println("\n=== STATEMENT ACCOUNT " + accountNumber + " ===");
        System.out.println("Pemegang: " + accountHolderName);
        System.out.println("Tipe: " + accountType);
        System.out.println("Saldo Saat Ini: Rp " + balance);
        System.out.println("\nRiwayat Transaksi (5 terakhir):");

        int start = Math.max(0, transactionCount - 5);
        for (int i = start; i < transactionCount; i++) {
            System.out.println(transactionHistory[i].getTransactionInfo());
        }
    }

    // Helper method untuk menambah transaction
    private void addTransaction(String type, double amount, String description) {
        if (transactionCount < transactionHistory.length) {
            transactionHistory[transactionCount] = new Transaction(
                    "TRX" + (transactionCount + 1), type, amount, description
            );
            transactionCount++;
        }
    }
}

// Implementasikan class Transaction (untuk history)
class Transaction {
    String transactionId;
    String type;
    double amount;
    String timestamp;
    String description;

    // Constructor
    public Transaction(String transactionId, String type, double amount, String description) {
        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.description = description;

        // Generate timestamp
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.timestamp = LocalDateTime.now().format(formatter);
    }

    public String getTransactionInfo() {
        return String.format("[%s] %s - %s: Rp %.2f - %s",
                timestamp, transactionId, type, amount, description);
    }
}

// Implementasikan class Customer
class Customer {
    String customerId;
    String name;
    String phone;
    String email;
    BankAccount[] accounts;
    int accountCount;

    // Constructor
    public Customer(String customerId, String name, String phone, String email) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.accounts = new BankAccount[10]; // Max 10 accounts per customer
        this.accountCount = 0;
    }

    // Methods untuk mengelola multiple accounts
    public void addAccount(BankAccount account) {
        if (accountCount < accounts.length) {
            accounts[accountCount] = account;
            accountCount++;
            System.out.println("Account " + account.accountNumber + " ditambahkan untuk " + name);
        } else {
            System.out.println("ERROR: Maksimal 10 account per customer.");
        }
    }

    public double getTotalBalance() {
        double total = 0;
        for (int i = 0; i < accountCount; i++) {
            total += accounts[i].getBalance();
        }
        return total;
    }

    public void displayCustomerInfo() {
        System.out.println("\n=== INFORMASI CUSTOMER ===");
        System.out.println("ID: " + customerId);
        System.out.println("Nama: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Jumlah Account: " + accountCount);
        System.out.println("\nDaftar Account:");
        for (int i = 0; i < accountCount; i++) {
            System.out.println((i+1) + ". " + accounts[i].getAccountStatus());
        }
    }

    public BankAccount getAccountByNumber(String accountNumber) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].accountNumber.equals(accountNumber)) {
                return accounts[i];
            }
        }
        return null;
    }
}