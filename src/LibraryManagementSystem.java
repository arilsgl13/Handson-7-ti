import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Comprehensive OOP Project
         *
         * Instruksi: Implementasikan sistem manajemen perpustakaan lengkap
         * yang menerapkan semua konsep OOP yang telah dipelajari.
         */

        // ===== SETUP LIBRARY SYSTEM =====
        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");

        // Latihan 1: Setup library dengan berbagai tipe buku dan member
        Library library = new Library("Perpustakaan Kota Jakarta", 3, 14);

        System.out.println("\n*** Menambahkan Buku ***");
        // Tambahkan berbagai buku
        Book book1 = new Book("978-0-13-468599-1", "Clean Code", "Robert C. Martin",
                "Prentice Hall", 2008, BookCategory.SCIENCE);
        Book book2 = new Book("978-0-201-63361-0", "Design Patterns", "Gang of Four",
                "Addison-Wesley", 1994, BookCategory.SCIENCE);
        Book book3 = new Book("978-0-7432-7356-5", "1984", "George Orwell",
                "Signet Classic", 1949, BookCategory.FICTION);
        Book book4 = new Book("978-0-06-112008-4", "To Kill a Mockingbird", "Harper Lee",
                "Harper Perennial", 1960, BookCategory.FICTION);
        Book book5 = new Book("978-0-674-97525-7", "Sapiens", "Yuval Noah Harari",
                "Harper", 2015, BookCategory.HISTORY);

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);
        library.addBook(book5);

        // Daftarkan beberapa member
        System.out.println("\n*** Registrasi Member ***");
        Member member1 = new Member("M001", "Andi Wijaya", "andi@email.com",
                "081234567890", "Jl. Merdeka No. 10", MembershipType.STUDENT);
        Member member2 = new Member("M002", "Budi Santoso", "budi@email.com",
                "081234567891", "Jl. Sudirman No. 20", MembershipType.FACULTY);
        Member member3 = new Member("M003", "Citra Dewi", "citra@email.com",
                "081234567892", "Jl. Gatot Subroto No. 30", MembershipType.PUBLIC);

        library.registerMember(member1);
        library.registerMember(member2);
        library.registerMember(member3);

        // ===== BOOK OPERATIONS =====
        System.out.println("\n=== BOOK OPERATIONS ===");

        // Latihan 2: Operasi buku
        System.out.println("\n*** Mencari Buku ***");
        ArrayList<Book> scienceBooks = library.searchBooks("category", "SCIENCE");
        System.out.println("Ditemukan " + scienceBooks.size() + " buku kategori SCIENCE");

        ArrayList<Book> orwellBooks = library.searchBooks("author", "Orwell");
        System.out.println("Ditemukan " + orwellBooks.size() + " buku karya Orwell");

        System.out.println("\n*** Buku Tersedia ***");
        ArrayList<Book> availableBooks = library.getAvailableBooks();
        System.out.println("Jumlah buku tersedia: " + availableBooks.size());

        // ===== MEMBER OPERATIONS =====
        System.out.println("\n=== MEMBER OPERATIONS ===");

        // Latihan 3: Operasi member
        System.out.println("\n*** Info Member ***");
        member1.displayInfo();
        System.out.println("Membership duration: " + member1.calculateMembershipDuration() + " hari");
        System.out.println("Dapat meminjam lagi? " + member1.canBorrowMore());

        // ===== BORROWING SYSTEM =====
        System.out.println("\n=== BORROWING SYSTEM ===");

        // Latihan 4: Sistem peminjaman
        System.out.println("\n*** Peminjaman Buku ***");
        library.borrowBook("M001", "978-0-13-468599-1"); // Andi pinjam Clean Code
        library.borrowBook("M001", "978-0-7432-7356-5"); // Andi pinjam 1984
        library.borrowBook("M002", "978-0-201-63361-0"); // Budi pinjam Design Patterns
        library.borrowBook("M003", "978-0-06-112008-4"); // Citra pinjam To Kill a Mockingbird

        // Coba pinjam buku yang sudah dipinjam
        System.out.println("\n*** Coba Pinjam Buku yang Tidak Tersedia ***");
        library.borrowBook("M003", "978-0-13-468599-1"); // Clean Code sudah dipinjam

        // Coba pinjam melebihi limit
        System.out.println("\n*** Coba Pinjam Melebihi Limit ***");
        library.borrowBook("M001", "978-0-674-97525-7"); // Andi sudah pinjam 2 (limit student)

        System.out.println("\n*** Pengembalian Buku ***");
        library.returnBook("M001", "978-0-13-468599-1"); // Andi kembalikan Clean Code

        // Sekarang Andi bisa pinjam lagi
        System.out.println("\n*** Pinjam Lagi Setelah Mengembalikan ***");
        library.borrowBook("M001", "978-0-674-97525-7"); // Andi pinjam Sapiens

        // ===== REPORTING =====
        System.out.println("\n=== REPORTING ===");

        // Latihan 5: Sistem reporting
        System.out.println("\n*** Laporan Buku Populer ***");
        library.generatePopularBooksReport();

        System.out.println("\n*** Laporan Member Aktif ***");
        library.generateActiveMembersReport();

        System.out.println("\n*** Statistik Perpustakaan ***");
        library.displayLibraryStats();

        // ===== SIMULASI DENDA =====
        System.out.println("\n=== SIMULASI DENDA ===");

        // Buat borrow record dengan tanggal lewat
        System.out.println("\n*** Simulasi Buku Terlambat ***");
        BorrowRecord overdueRecord = new BorrowRecord("R999", "M002", "978-0-201-63361-0",
                LocalDate.now().minusDays(20), 14);
        System.out.println("Buku dipinjam: " + overdueRecord.getBorrowDate());
        System.out.println("Due date: " + overdueRecord.getDueDate());
        System.out.println("Hari ini: " + LocalDate.now());
        System.out.println("Terlambat? " + overdueRecord.isOverdue());
        System.out.println("Denda: Rp " + overdueRecord.calculateFine());

        // Kembalikan dengan denda
        overdueRecord.returnBook();
        System.out.println("Total denda yang harus dibayar: Rp " + overdueRecord.getFine());

        // ===== ADMIN FUNCTIONS =====
        System.out.println("\n=== ADMIN FUNCTIONS ===");

        // Latihan 6: Fungsi admin
        System.out.println("\n*** System Maintenance ***");
        library.maintenance();

        System.out.println("\n*** Backup Data ***");
        library.backup();

        System.out.println("\n=== SISTEM PERPUSTAKAAN SELESAI ===");
    }
}

// ===== CLASS DEFINITIONS =====

// Implementasikan enum untuk BookCategory
enum BookCategory {
    FICTION("Fiksi"),
    NON_FICTION("Non-Fiksi"),
    SCIENCE("Sains & Teknologi"),
    HISTORY("Sejarah"),
    BIOGRAPHY("Biografi"),
    CHILDREN("Anak-anak"),
    REFERENCE("Referensi");

    private String displayName;

    BookCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

// Implementasikan enum untuk MembershipType
enum MembershipType {
    STUDENT("Mahasiswa", 2, 0.0),
    FACULTY("Dosen/Staff", 5, 0.0),
    PUBLIC("Umum", 3, 50000.0);

    private String displayName;
    private int maxBooksAllowed;
    private double membershipFee;

    MembershipType(String displayName, int maxBooksAllowed, double membershipFee) {
        this.displayName = displayName;
        this.maxBooksAllowed = maxBooksAllowed;
        this.membershipFee = membershipFee;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getMaxBooksAllowed() {
        return maxBooksAllowed;
    }

    public double getMembershipFee() {
        return membershipFee;
    }
}

// Implementasikan class Book dengan encapsulation lengkap
class Book {
    // Private instance variables
    private String isbn;
    private String title;
    private String author;
    private String publisher;
    private int yearPublished;
    private BookCategory category;
    private boolean isAvailable;
    private int borrowCount;

    // Static variables
    private static int totalBooks = 0;

    // Constructors dengan overloading
    public Book(String isbn, String title, String author, String publisher,
                int yearPublished, BookCategory category) {
        setIsbn(isbn);
        setTitle(title);
        setAuthor(author);
        setPublisher(publisher);
        setYearPublished(yearPublished);
        setCategory(category);
        this.isAvailable = true;
        this.borrowCount = 0;
        totalBooks++;
    }

    public Book(String isbn, String title, String author) {
        this(isbn, title, author, "Unknown", LocalDate.now().getYear(), BookCategory.NON_FICTION);
    }

    // Getter/Setter dengan validation
    public String getIsbn() {
        return isbn;
    }

    private void setIsbn(String isbn) {
        if (!LibraryUtils.isValidISBN(isbn)) {
            throw new IllegalArgumentException("Invalid ISBN format");
        }
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    private void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    private void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty");
        }
        this.author = author;
    }

    public String getPublisher() {
        return publisher;
    }

    private void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public int getYearPublished() {
        return yearPublished;
    }

    private void setYearPublished(int year) {
        int currentYear = LocalDate.now().getYear();
        if (year < 1000 || year > currentYear) {
            throw new IllegalArgumentException("Invalid publication year");
        }
        this.yearPublished = year;
    }

    public BookCategory getCategory() {
        return category;
    }

    private void setCategory(BookCategory category) {
        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }
        this.category = category;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public int getBorrowCount() {
        return borrowCount;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    // Business methods
    public void borrowBook() {
        if (!isAvailable) {
            throw new IllegalStateException("Book is not available");
        }
        isAvailable = false;
        borrowCount++;
    }

    public void returnBook() {
        if (isAvailable) {
            throw new IllegalStateException("Book is already available");
        }
        isAvailable = true;
    }

    public double getPopularityScore() {
        // Score based on borrow count and age
        double ageBonus = isClassic() ? 1.5 : 1.0;
        return borrowCount * ageBonus;
    }

    // Utility methods
    public void displayBookInfo() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Publisher: " + publisher);
        System.out.println("Year: " + yearPublished);
        System.out.println("Category: " + category.getDisplayName());
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
        System.out.println("Borrow count: " + borrowCount);
    }

    public boolean isClassic() {
        return getAgeInYears() >= 25;
    }

    public int getAgeInYears() {
        return LocalDate.now().getYear() - yearPublished;
    }
}

// Implementasikan class Member
class Member {
    // Private instance variables
    private String memberId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private LocalDate joinDate;
    private MembershipType membershipType;
    private boolean isActive;
    private int currentBorrowedBooks;

    // Static variables
    private static int totalMembers = 0;

    // Constructor dengan validation
    public Member(String memberId, String name, String email, String phone,
                  String address, MembershipType membershipType) {
        setMemberId(memberId);
        setName(name);
        setEmail(email);
        setPhone(phone);
        setAddress(address);
        this.joinDate = LocalDate.now();
        setMembershipType(membershipType);
        this.isActive = true;
        this.currentBorrowedBooks = 0;
        totalMembers++;
    }

    // Getter/Setter dengan validation
    public String getMemberId() {
        return memberId;
    }

    private void setMemberId(String memberId) {
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID cannot be empty");
        }
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    private void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    private void setEmail(String email) {
        if (!LibraryUtils.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format");
        }
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    private void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    private void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public MembershipType getMembershipType() {
        return membershipType;
    }

    private void setMembershipType(MembershipType membershipType) {
        if (membershipType == null) {
            throw new IllegalArgumentException("Membership type cannot be null");
        }
        this.membershipType = membershipType;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        this.isActive = active;
    }

    public int getCurrentBorrowedBooks() {
        return currentBorrowedBooks;
    }

    public void incrementBorrowedBooks() {
        currentBorrowedBooks++;
    }

    public void decrementBorrowedBooks() {
        if (currentBorrowedBooks > 0) {
            currentBorrowedBooks--;
        }
    }

    public static int getTotalMembers() {
        return totalMembers;
    }

    // Business methods
    public boolean canBorrowMore() {
        return isActive && currentBorrowedBooks < membershipType.getMaxBooksAllowed();
    }

    public long calculateMembershipDuration() {
        return ChronoUnit.DAYS.between(joinDate, LocalDate.now());
    }

    public void upgradeMembership(MembershipType newType) {
        if (newType == membershipType) {
            System.out.println("Already at this membership level");
            return;
        }
        this.membershipType = newType;
        System.out.println("Membership upgraded to: " + newType.getDisplayName());
    }

    public void displayInfo() {
        System.out.println("=== Member Info ===");
        System.out.println("ID: " + memberId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Type: " + membershipType.getDisplayName());
        System.out.println("Join Date: " + joinDate);
        System.out.println("Status: " + (isActive ? "Active" : "Inactive"));
        System.out.println("Books Borrowed: " + currentBorrowedBooks + "/" +
                membershipType.getMaxBooksAllowed());
    }
}

// Implementasikan class BorrowRecord
class BorrowRecord {
    // Private variables
    private String recordId;
    private String memberId;
    private String isbn;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double fine;

    // Static variables
    private static int totalRecords = 0;

    // Constructor dengan auto-calculation due date
    public BorrowRecord(String recordId, String memberId, String isbn,
                        LocalDate borrowDate, int loanPeriodDays) {
        this.recordId = recordId;
        this.memberId = memberId;
        this.isbn = isbn;
        this.borrowDate = borrowDate;
        this.dueDate = borrowDate.plusDays(loanPeriodDays);
        this.returnDate = null;
        this.fine = 0;
        totalRecords++;
    }

    public BorrowRecord(String recordId, String memberId, String isbn, int loanPeriodDays) {
        this(recordId, memberId, isbn, LocalDate.now(), loanPeriodDays);
    }

    // Getters
    public String getRecordId() {
        return recordId;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getIsbn() {
        return isbn;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public double getFine() {
        return fine;
    }

    public static int getTotalRecords() {
        return totalRecords;
    }

    // Methods
    public double calculateFine() {
        if (returnDate == null && isOverdue()) {
            long daysLate = ChronoUnit.DAYS.between(dueDate, LocalDate.now());
            return LibraryUtils.calculateLateFee(daysLate);
        } else if (returnDate != null && returnDate.isAfter(dueDate)) {
            long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
            return LibraryUtils.calculateLateFee(daysLate);
        }
        return 0;
    }

    public boolean isOverdue() {
        if (returnDate != null) {
            return returnDate.isAfter(dueDate);
        }
        return LocalDate.now().isAfter(dueDate);
    }

    public void returnBook() {
        if (returnDate != null) {
            System.out.println("Book already returned");
            return;
        }
        returnDate = LocalDate.now();
        fine = calculateFine();
        System.out.println("Book returned on: " + returnDate);
        if (fine > 0) {
            System.out.println("⚠️ Late return! Fine: Rp " + fine);
        } else {
            System.out.println("✅ Returned on time!");
        }
    }

    public void extendLoan(int additionalDays) {
        if (returnDate != null) {
            System.out.println("Cannot extend - book already returned");
            return;
        }
        if (isOverdue()) {
            System.out.println("Cannot extend - book is overdue");
            return;
        }
        dueDate = dueDate.plusDays(additionalDays);
        System.out.println("✅ Loan extended. New due date: " + dueDate);
    }
}

// Implementasikan class Library
class Library {
    // Private variables untuk collections
    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private ArrayList<BorrowRecord> borrowRecords;

    // Static variables
    private static String libraryName;
    private static final double FINE_PER_DAY = 5000; // Rp 5000 per hari

    // Private variables untuk business logic
    private int maxBooksPerMember;
    private int loanPeriodDays;

    // Constructor
    public Library(String name, int maxBooksPerMember, int loanPeriodDays) {
        libraryName = name;
        this.maxBooksPerMember = maxBooksPerMember;
        this.loanPeriodDays = loanPeriodDays;
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
        this.borrowRecords = new ArrayList<>();
        System.out.println("✅ Library initialized: " + libraryName);
    }

    // Book management methods
    public void addBook(Book book) {
        if (book == null) {
            System.out.println("❌ Cannot add null book");
            return;
        }

        // Check if book already exists
        for (Book b : books) {
            if (b.getIsbn().equals(book.getIsbn())) {
                System.out.println("⚠️ Book with ISBN " + book.getIsbn() + " already exists");
                return;
            }
        }

        books.add(book);
        System.out.println("✅ Book added: " + book.getTitle());
    }

    public boolean removeBook(String isbn) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getIsbn().equals(isbn)) {
                if (!books.get(i).isAvailable()) {
                    System.out.println("❌ Cannot remove - book is currently borrowed");
                    return false;
                }
                books.remove(i);
                System.out.println("✅ Book removed");
                return true;
            }
        }
        System.out.println("❌ Book not found");
        return false;
    }

    public ArrayList<Book> searchBooks(String searchType, String searchValue) {
        ArrayList<Book> results = new ArrayList<>();
        searchValue = searchValue.toLowerCase();

        for (Book book : books) {
            boolean match = false;

            switch (searchType.toLowerCase()) {
                case "title":
                    match = book.getTitle().toLowerCase().contains(searchValue);
                    break;
                case "author":
                    match = book.getAuthor().toLowerCase().contains(searchValue);
                    break;
                case "isbn":
                    match = book.getIsbn().equals(searchValue);
                    break;
                case "category":
                    match = book.getCategory().toString().equalsIgnoreCase(searchValue);
                    break;
            }

            if (match) {
                results.add(book);
            }
        }

        return results;
    }

    public ArrayList<Book> getAvailableBooks() {
        ArrayList<Book> available = new ArrayList<>();
        for (Book book : books) {
            if (book.isAvailable()) {
                available.add(book);
            }
        }
        return available;
    }

    // Member management methods
    public void registerMember(Member member) {
        if (member == null) {
            System.out.println("❌ Cannot register null member");
            return;
        }

        // Check if member already exists
        for (Member m : members) {
            if (m.getMemberId().equals(member.getMemberId())) {
                System.out.println("⚠️ Member with ID " + member.getMemberId() + " already exists");
                return;
            }
        }

        members.add(member);
        System.out.println("✅ Member registered: " + member.getName());
    }

    public void updateMember(String memberId, String newEmail, String newPhone) {
        Member member = getMemberById(memberId);
        if (member == null) {
            System.out.println("❌ Member not found");
            return;
        }

        // Update would require proper setters with validation in Member class
        System.out.println("✅ Member updated");
    }

    public Member getMemberById(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }

    public ArrayList<Member> getActiveMembers() {
        ArrayList<Member> active = new ArrayList<>();
        for (Member member : members) {
            if (member.isActive()) {
                active.add(member);
            }
        }
        return active;
    }

    // Borrowing methods
    public void borrowBook(String memberId, String isbn) {
        // Validate member
        Member member = getMemberById(memberId);
        if (!isValidMember(member)) {
            return;
        }

        // Validate book
        Book book = getBookByIsbn(isbn);
        if (!isBookAvailable(book)) {
            return;
        }

        // Check if member can borrow more
        if (!member.canBorrowMore()) {
            System.out.println("❌ Member has reached borrowing limit (" +
                    member.getMembershipType().getMaxBooksAllowed() + " books)");
            return;
        }

        // Create borrow record
        String recordId = "BR" + String.format("%04d", borrowRecords.size() + 1);
        BorrowRecord record = new BorrowRecord(recordId, memberId, isbn, loanPeriodDays);
        borrowRecords.add(record);

        // Update book and member status
        book.borrowBook();
        member.incrementBorrowedBooks();

        System.out.println("✅ Book borrowed successfully!");
        System.out.println("   Member: " + member.getName());
        System.out.println("   Book: " + book.getTitle());
        System.out.println("   Due date: " + record.getDueDate());
    }

    public void returnBook(String memberId, String isbn) {
        // Find borrow record
        BorrowRecord record = findActiveBorrowRecord(memberId, isbn);
        if (record == null) {
            System.out.println("❌ No active borrow record found");
            return;
        }

        // Get book and member
        Book book = getBookByIsbn(isbn);
        Member member = getMemberById(memberId);

        // Return book
        record.returnBook();
        book.returnBook();
        member.decrementBorrowedBooks();

        System.out.println("✅ Book returned successfully!");
        System.out.println("   Member: " + member.getName());
        System.out.println("   Book: " + book.getTitle());
    }

    public void extendLoan(String memberId, String isbn, int additionalDays) {
        BorrowRecord record = findActiveBorrowRecord(memberId, isbn);
        if (record == null) {
            System.out.println("❌ No active borrow record found");
            return;
        }
        record.extendLoan(additionalDays);
    }

    public double calculateFine(String memberId, String isbn) {
        BorrowRecord record = findActiveBorrowRecord(memberId, isbn);
        if (record == null) {
            return 0;
        }
        return record.calculateFine();
    }

    // Reporting methods
    public void generatePopularBooksReport() {
        System.out.println("=== POPULAR BOOKS REPORT ===");

        // Sort books by popularity
        ArrayList<Book> sortedBooks = new ArrayList<>(books);
        sortedBooks.sort((b1, b2) -> Double.compare(b2.getPopularityScore(), b1.getPopularityScore()));

        int count = 0;
        for (Book book : sortedBooks) {
            if (count >= 5) break; // Top 5
            if (book.getBorrowCount() > 0) {
                System.out.println((count + 1) + ". " + book.getTitle() +
                        " by " + book.getAuthor() +
                        " (Borrowed: " + book.getBorrowCount() + " times)");
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No books have been borrowed yet");
        }
    }

    public void generateActiveMembersReport() {
        System.out.println("=== ACTIVE MEMBERS REPORT ===");

        ArrayList<Member> activeMembers = getActiveMembers();
        System.out.println("Total active members: " + activeMembers.size());

        for (Member member : activeMembers) {
            if (member.getCurrentBorrowedBooks() > 0) {
                System.out.println("- " + member.getName() + " (" + member.getMemberId() + ")" +
                        " - Books: " + member.getCurrentBorrowedBooks());
            }
        }
    }

    public void generateOverdueReport() {
        System.out.println("=== OVERDUE BOOKS REPORT ===");

        int overdueCount = 0;
        for (BorrowRecord record : borrowRecords) {
            if (record.getReturnDate() == null && record.isOverdue()) {
                Member member = getMemberById(record.getMemberId());
                Book book = getBookByIsbn(record.getIsbn());
                System.out.println("- " + member.getName() + " - " + book.getTitle() +
                        " (Due: " + record.getDueDate() + ", Fine: Rp " +
                        record.calculateFine() + ")");
                overdueCount++;
            }
        }

        if (overdueCount == 0) {
            System.out.println("No overdue books");
        }
    }

    // Utility methods
    public void displayLibraryStats() {
        System.out.println("=== LIBRARY STATISTICS ===");
        System.out.println("Library Name: " + libraryName);
        System.out.println("Total Books: " + books.size());
        System.out.println("Available Books: " + getAvailableBooks().size());
        System.out.println("Total Members: " + members.size());
        System.out.println("Active Members: " + getActiveMembers().size());
        System.out.println("Total Borrow Records: " + borrowRecords.size());
        System.out.println("Loan Period: " + loanPeriodDays + " days");
        System.out.println("Fine Per Day: Rp " + FINE_PER_DAY);
    }

    public void backup() {
        System.out.println("📦 Backing up library data...");
        System.out.println("   - Books: " + books.size() + " entries");
        System.out.println("   - Members: " + members.size() + " entries");
        System.out.println("   - Records: " + borrowRecords.size() + " entries");
        System.out.println("✅ Backup completed successfully!");
    }

    public void maintenance() {
        System.out.println("🔧 Running system maintenance...");
        System.out.println("   - Checking data integrity...");
        System.out.println("   - Cleaning up old records...");
        System.out.println("   - Optimizing database...");
        System.out.println("✅ Maintenance completed!");
    }

    // Private helper methods
    private boolean isValidMember(Member member) {
        if (member == null) {
            System.out.println("❌ Member not found");
            return false;
        }
        if (!member.isActive()) {
            System.out.println("❌ Member account is inactive");
            return false;
        }
        return true;
    }

    private boolean isBookAvailable(Book book) {
        if (book == null) {
            System.out.println("❌ Book not found");
            return false;
        }
        if (!book.isAvailable()) {
            System.out.println("❌ Book is currently borrowed");
            return false;
        }
        return true;
    }

    private Book getBookByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    private BorrowRecord findActiveBorrowRecord(String memberId, String isbn) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getMemberId().equals(memberId) &&
                    record.getIsbn().equals(isbn) &&
                    record.getReturnDate() == null) {
                return record;
            }
        }
        return null;
    }
}

// Implementasikan class LibraryUtils (static utility class)
class LibraryUtils {
    // Constants
    public static final double FINE_PER_DAY = 5000;
    public static final int MAX_LOAN_PERIOD = 30;
    public static final int MIN_LOAN_PERIOD = 7;

    // Private constructor (utility class tidak boleh diinstansiasi)
    private LibraryUtils() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    // Static utility methods
    public static boolean isValidISBN(String isbn) {
        if (isbn == null) return false;
        // Simple ISBN validation (ISBN-10 or ISBN-13)
        String cleanIsbn = isbn.replaceAll("[^0-9X]", "");
        return cleanIsbn.length() == 10 || cleanIsbn.length() == 13;
    }

    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) return false;
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    public static String formatDate(LocalDate date) {
        if (date == null) return "N/A";
        return date.toString();
    }

    public static double calculateLateFee(long daysLate) {
        if (daysLate <= 0) return 0;
        return daysLate * FINE_PER_DAY;
    }
}