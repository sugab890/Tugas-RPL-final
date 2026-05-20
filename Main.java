import java.util.Scanner;

/**
 * Kelas Main adalah titik masuk aplikasi dan antarmuka konsol interaktif.
 * Mengelola alur login, menu utama, dan exception handling.
 */
public class Main {

    private static TokoManager tokoManager = new TokoManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        setup(); // Inisialisasi data awal

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   SISTEM MANAJEMEN TOKO - v1.0       ║");
        System.out.println("╚══════════════════════════════════════╝");

        // Proses Login
        User userAktif = prosesLogin();

        // Jika login berhasil, tampilkan menu utama
        if (userAktif != null) {
            menuUtama(userAktif);
        }

        System.out.println("\nTerima kasih telah menggunakan Sistem Manajemen Toko!");
        scanner.close();
    }

    /**
     * Menyiapkan data awal (pre-condition) sebelum aplikasi digunakan.
     */
    private static void setup() {
        // Data User Admin
        User admin = new User(1, "admin", "123");
        tokoManager.tambahUser(admin);

        // Data Stok Awal
        Stok stokAwal = new Stok(101, "Minyak Goreng 2L", 35000, 15);
        tokoManager.tambahStok(stokAwal);

        System.out.println("[SISTEM] Data awal berhasil dimuat.\n");
    }

    /**
     * Menangani alur login. Mengulang input jika gagal.
     * @return objek User yang berhasil login, atau null jika keluar.
     */
    private static User prosesLogin() {
        System.out.println("--- SILAKAN LOGIN ---");
        while (true) {
            System.out.print("Username : ");
            String username = scanner.nextLine().trim();
            System.out.print("Password : ");
            String password = scanner.nextLine().trim();

            User user = tokoManager.cariUserBerdasarkanUsername(username);
            if (user != null && user.login(username, password)) {
                System.out.println("[SUKSES] Login berhasil! Selamat datang, " + user.getUsername() + ".\n");
                return user;
            } else {
                System.out.println("[ERROR] Username atau password salah. Silakan coba lagi.\n");
            }
        }
    }

    /**
     * Menampilkan dan mengelola menu utama setelah login.
     */
    private static void menuUtama(User userAktif) {
        boolean berjalan = true;

        while (berjalan) {
            System.out.println("\n========== MENU UTAMA ==========");
            System.out.println("  1. Tambah Stok");
            System.out.println("  2. Ubah Stok");
            System.out.println("  3. Hapus Stok");
            System.out.println("  4. Proses Transaksi");
            System.out.println("  5. Laporan Penjualan");
            System.out.println("  6. Logout / Keluar");
            System.out.println("================================");
            System.out.print("Pilih menu [1-6]: ");

            String inputStr = scanner.nextLine().trim();
            int pilihan;

            // Exception Handling: mencegah crash jika input bukan angka
            try {
                pilihan = Integer.parseInt(inputStr);
            } catch (NumberFormatException e) {
                System.out.println("[PERINGATAN] Input tidak valid! Harap masukkan angka 1-6.");
                continue;
            }

            switch (pilihan) {
                case 1:
                    menuTambahStok();
                    break;
                case 2:
                    menuUbahStok();
                    break;
                case 3:
                    menuHapusStok();
                    break;
                case 4:
                    menuProsesTransaksi(userAktif);
                    break;
                case 5:
                    System.out.println();
                    tokoManager.tampilkanSemuaStok();
                    tokoManager.tampilkanLaporanPenjualan();
                    break;
                case 6:
                    userAktif.logout();
                    berjalan = false;
                    break;
                default:
                    System.out.println("[PERINGATAN] Pilihan tidak tersedia. Masukkan angka 1-6.");
            }
        }
    }

    // =============================================
    //   SUB-MENU HANDLER
    // =============================================

    private static void menuTambahStok() {
        System.out.println("\n--- TAMBAH STOK BARU ---");
        try {
            System.out.print("ID Barang  : ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Nama Barang: ");
            String nama = scanner.nextLine().trim();

            System.out.print("Harga      : ");
            float harga = Float.parseFloat(scanner.nextLine().trim());

            System.out.print("Jumlah Stok: ");
            int jumlah = Integer.parseInt(scanner.nextLine().trim());

            if (tokoManager.cariStokBerdasarkanId(id) != null) {
                System.out.println("[GAGAL] ID " + id + " sudah digunakan. Gunakan ID lain.");
                return;
            }

            Stok stokBaru = new Stok(id, nama, harga, jumlah);
            tokoManager.tambahStok(stokBaru);

        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Input angka tidak valid. Operasi dibatalkan.");
        }
    }

    private static void menuUbahStok() {
        System.out.println("\n--- UBAH DATA STOK ---");
        tokoManager.tampilkanSemuaStok();
        try {
            System.out.print("Masukkan ID Stok yang ingin diubah: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Nama Barang Baru : ");
            String nama = scanner.nextLine().trim();

            System.out.print("Harga Baru       : ");
            float harga = Float.parseFloat(scanner.nextLine().trim());

            System.out.print("Jumlah Stok Baru : ");
            int jumlah = Integer.parseInt(scanner.nextLine().trim());

            Stok dataBaru = new Stok(id, nama, harga, jumlah);
            tokoManager.ubahStok(id, dataBaru);

        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Input angka tidak valid. Operasi dibatalkan.");
        }
    }

    private static void menuHapusStok() {
        System.out.println("\n--- HAPUS STOK ---");
        tokoManager.tampilkanSemuaStok();
        try {
            System.out.print("Masukkan ID Stok yang ingin dihapus: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            tokoManager.hapusStok(id);

        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Input angka tidak valid. Operasi dibatalkan.");
        }
    }

    private static void menuProsesTransaksi(User userAktif) {
        System.out.println("\n--- PROSES TRANSAKSI PENJUALAN ---");
        tokoManager.tampilkanSemuaStok();
        try {
            System.out.print("ID Stok yang dibeli : ");
            int stokId = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Jumlah Pembelian    : ");
            int qty = Integer.parseInt(scanner.nextLine().trim());

            Transaksi hasil = tokoManager.prosesTransaksi(userAktif.getId(), stokId, qty);

            if (hasil != null) {
                // Ambil data barang untuk ditampilkan di struk
                Stok barang = tokoManager.cariStokBerdasarkanId(stokId);
                String namaBarang = (barang != null) ? barang.getNamaBarang() : "Unknown";
                float harga = (barang != null) ? barang.getHarga() : 0;
                hasil.tampilkanStruk(namaBarang, harga, userAktif.getUsername());
                System.out.println("[SUKSES] Transaksi berhasil diproses.");
            } else {
                System.out.println("[GAGAL] Transaksi gagal. Pastikan ID Stok benar dan stok mencukupi.");
            }

        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Input angka tidak valid. Operasi dibatalkan.");
        }
    }
}
