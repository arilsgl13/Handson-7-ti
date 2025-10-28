import java.util.Scanner;

public class IntroToOOPPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Introduction to OOP
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * perbedaan antara pemrograman prosedural dan object-oriented.
         */

        // ===== SEBELUM OOP: CARA PROSEDURAL =====
        System.out.println("=== SEBELUM OOP: CARA PROSEDURAL ===");

        // Latihan 1: Data mahasiswa dengan variabel terpisah (cara lama)
        String namaMhs1 = "Budi Santoso";
        String nimMhs1 = "2101001";
        String jurusanMhs1 = "Teknik Informatika";
        double ipkMhs1 = 3.75;

        String namaMhs2 = "Siti Nurhaliza";
        String nimMhs2 = "2101002";
        String jurusanMhs2 = "Sistem Informasi";
        double ipkMhs2 = 3.50;

        String namaMhs3 = "Ahmad Rizki";
        String nimMhs3 = "2101003";
        String jurusanMhs3 = "Teknik Komputer";
        double ipkMhs3 = 3.25;

        // Print semua data mahasiswa menggunakan cara prosedural
        System.out.println("Mahasiswa 1:");
        System.out.println("Nama: " + namaMhs1);
        System.out.println("NIM: " + nimMhs1);
        System.out.println("Jurusan: " + jurusanMhs1);
        System.out.println("IPK: " + ipkMhs1);
        System.out.println();

        System.out.println("Mahasiswa 2:");
        System.out.println("Nama: " + namaMhs2);
        System.out.println("NIM: " + nimMhs2);
        System.out.println("Jurusan: " + jurusanMhs2);
        System.out.println("IPK: " + ipkMhs2);
        System.out.println();

        System.out.println("Mahasiswa 3:");
        System.out.println("Nama: " + namaMhs3);
        System.out.println("NIM: " + nimMhs3);
        System.out.println("Jurusan: " + jurusanMhs3);
        System.out.println("IPK: " + ipkMhs3);

        System.out.println("\n=== MASALAH DENGAN CARA PROSEDURAL ===");
        /*
         * 3 Masalah dengan cara prosedural:
         * 1. CODE DUPLICATION: Kode untuk print data mahasiswa diulang-ulang 3 kali
         * 2. SULIT MAINTAIN: Jika ingin menambah data baru (misal email), harus ubah di banyak tempat
         * 3. TIDAK SCALABLE: Bayangkan jika ada 100 mahasiswa, butuh 400 variabel terpisah!
         */

        // ===== DENGAN OOP: CARA OBJECT-ORIENTED =====
        System.out.println("\n=== DENGAN OOP: CARA OBJECT-ORIENTED ===");

        // Latihan 2: Menggunakan class Mahasiswa
        Mahasiswa mhs1 = new Mahasiswa("Budi Santoso", "2101001", "Teknik Informatika", 3.75);
        Mahasiswa mhs2 = new Mahasiswa("Siti Nurhaliza", "2101002", "Sistem Informasi", 3.50);
        Mahasiswa mhs3 = new Mahasiswa("Ahmad Rizki", "2101003", "Teknik Komputer", 3.25);

        // Print menggunakan method dari class
        mhs1.tampilkanInfo();
        System.out.println("Lulus: " + (mhs1.cekKelulusan() ? "Ya" : "Tidak"));
        System.out.println("Predikat: " + mhs1.hitungPredikat());
        System.out.println();

        mhs2.tampilkanInfo();
        System.out.println("Lulus: " + (mhs2.cekKelulusan() ? "Ya" : "Tidak"));
        System.out.println("Predikat: " + mhs2.hitungPredikat());
        System.out.println();

        mhs3.tampilkanInfo();
        System.out.println("Lulus: " + (mhs3.cekKelulusan() ? "Ya" : "Tidak"));
        System.out.println("Predikat: " + mhs3.hitungPredikat());

        // ===== ANALOGI DUNIA NYATA =====
        System.out.println("\n=== ANALOGI DUNIA NYATA ===");

        // Latihan 3: Implementasi analogi perpustakaan
        Buku buku1 = new Buku("Java Programming", "James Gosling", "978-0134685991", 2018);
        Buku buku2 = new Buku("Clean Code", "Robert Martin", "978-0132350884", 2008);
        Buku buku3 = new Buku("Design Patterns", "Gang of Four", "978-0201633610", 1994);

        Perpustakaan perpus = new Perpustakaan("Perpustakaan Kampus XYZ");

        System.out.println("\n--- Informasi Buku ---");
        buku1.tampilkanInfo();
        buku2.tampilkanInfo();
        buku3.tampilkanInfo();

        System.out.println("\n--- Simulasi Peminjaman ---");
        perpus.pinjamBuku(mhs1, buku1);
        perpus.pinjamBuku(mhs2, buku2);
        perpus.pinjamBuku(mhs1, buku3);

        System.out.println("\n--- Status Buku Setelah Peminjaman ---");
        buku1.tampilkanInfo();
        buku2.tampilkanInfo();
        buku3.tampilkanInfo();

        System.out.println("\n--- Pengembalian Buku ---");
        perpus.kembalikanBuku(mhs1, buku1);
        buku1.tampilkanInfo();

        // ===== KEUNTUNGAN OOP =====
        System.out.println("\n=== KEUNTUNGAN OOP ===");
        /*
         * 5 Keuntungan OOP yang dapat dirasakan:
         *
         * 1. REUSABILITY: Class dapat digunakan berulang kali untuk membuat banyak object
         *    Contoh: Class Mahasiswa digunakan untuk mhs1, mhs2, mhs3
         *
         * 2. MAINTAINABILITY: Perubahan pada struktur data hanya perlu dilakukan di satu tempat (class)
         *    Contoh: Jika ingin tambah field email, cukup edit class Mahasiswa
         *
         * 3. ENCAPSULATION: Data dan method yang bekerja pada data dijadikan satu dalam class
         *    Contoh: Data mahasiswa dan method tampilkanInfo() ada dalam satu class
         *
         * 4. MODULARITY: Kode lebih terorganisir dan mudah dipahami
         *    Contoh: Class Buku menangani semua hal tentang buku, Class Mahasiswa tentang mahasiswa
         *
         * 5. SCALABILITY: Mudah untuk menambah fitur baru tanpa merusak kode yang sudah ada
         *    Contoh: Bisa tambah method baru di class Mahasiswa tanpa ubah method yang sudah ada
         */
    }
}

// ===== DEFINISI CLASS =====

class Mahasiswa {
    // Instance variables
    String nama;
    String nim;
    String jurusan;
    double ipk;

    // Constructor
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    // Method untuk menampilkan informasi mahasiswa
    public void tampilkanInfo() {
        System.out.println("=== Data Mahasiswa ===");
        System.out.println("Nama    : " + nama);
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("IPK     : " + ipk);
    }

    // Method untuk mengecek apakah mahasiswa lulus (IPK >= 2.75)
    public boolean cekKelulusan() {
        return ipk >= 2.75;
    }

    // Method untuk menghitung predikat berdasarkan IPK
    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Summa Cum Laude";
        } else if (ipk >= 3.50) {
            return "Cum Laude";
        } else if (ipk >= 3.00) {
            return "Sangat Memuaskan";
        } else if (ipk >= 2.75) {
            return "Memuaskan";
        } else {
            return "Tidak Lulus";
        }
    }
}

class Buku {
    // Instance variables
    String judul;
    String penulis;
    String isbn;
    int tahunTerbit;
    boolean tersedia;

    // Constructor
    public Buku(String judul, String penulis, String isbn, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.isbn = isbn;
        this.tahunTerbit = tahunTerbit;
        this.tersedia = true; // Buku awalnya tersedia
    }

    // Method untuk menampilkan info buku
    public void tampilkanInfo() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("ISBN: " + isbn);
        System.out.println("Tahun: " + tahunTerbit);
        System.out.println("Status: " + (tersedia ? "Tersedia" : "Dipinjam"));
        System.out.println();
    }

    // Method untuk meminjam buku
    public boolean pinjam() {
        if (tersedia) {
            tersedia = false;
            return true;
        }
        return false;
    }

    // Method untuk mengembalikan buku
    public void kembalikan() {
        tersedia = true;
    }
}

class Perpustakaan {
    String namaPerpustakaan;

    public Perpustakaan(String nama) {
        this.namaPerpustakaan = nama;
    }

    // Method untuk meminjam buku
    public void pinjamBuku(Mahasiswa mahasiswa, Buku buku) {
        System.out.println(mahasiswa.nama + " mencoba meminjam buku '" + buku.judul + "'...");
        if (buku.pinjam()) {
            System.out.println("✓ Peminjaman berhasil!");
        } else {
            System.out.println("✗ Buku sedang dipinjam orang lain.");
        }
    }

    // Method untuk mengembalikan buku
    public void kembalikanBuku(Mahasiswa mahasiswa, Buku buku) {
        System.out.println(mahasiswa.nama + " mengembalikan buku '" + buku.judul + "'");
        buku.kembalikan();
        System.out.println("✓ Pengembalian berhasil!");
    }
}
