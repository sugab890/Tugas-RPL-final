import java.util.ArrayList;

/**
 * Kelas TokoManager adalah lapisan logika bisnis (Business Logic Layer).
 * Mengelola data Users, Stok, dan Transaksi secara in-memory.
 */
public class TokoManager {

    // List in-memory sebagai pengganti database sementara
    private ArrayList<User> listUsers;
    private ArrayList<Stok> listStok;
    private ArrayList<Transaksi> listTransaksi;

    public TokoManager() {
        listUsers = new ArrayList<>();
        listStok = new ArrayList<>();
        listTransaksi = new ArrayList<>();
    }

    // =============================================
    //   MANAJEMEN USER
    // =============================================

    public void tambahUser(User user) {
        listUsers.add(user);
    }

    /**
     * Mencari user berdasarkan username untuk proses login.
     */
    public User cariUserBerdasarkanUsername(String username) {
        for (User u : listUsers) {
            if (u.getUsername().equals(username)) {
                return u;
            }
        }
        return null;
    }

    // =============================================
    //   MANAJEMEN STOK
    // =============================================

    /**
     * Menambahkan barang baru ke daftar stok.
     */
    public void tambahStok(Stok stok) {
        listStok.add(stok);
        System.out.println("[SUKSES] Barang '" + stok.getNamaBarang() + "' berhasil ditambahkan.");
    }

    /**
     * Mengubah data stok berdasarkan ID.
     */
    public boolean ubahStok(int id, Stok dataBaru) {
        Stok s = cariStokBerdasarkanId(id);
        if (s != null) {
            s.setNamaBarang(dataBaru.getNamaBarang());
            s.setHarga(dataBaru.getHarga());
            s.setJumlahStok(dataBaru.getJumlahStok());
            System.out.println("[SUKSES] Stok ID " + id + " berhasil diubah.");
            return true;
        }
        System.out.println("[GAGAL] Stok dengan ID " + id + " tidak ditemukan.");
        return false;
    }

    /**
     * Menghapus stok berdasarkan ID.
     */
    public boolean hapusStok(int id) {
        Stok s = cariStokBerdasarkanId(id);
        if (s != null) {
            listStok.remove(s);
            System.out.println("[SUKSES] Stok ID " + id + " berhasil dihapus.");
            return true;
        }
        System.out.println("[GAGAL] Stok dengan ID " + id + " tidak ditemukan.");
        return false;
    }

    /**
     * Mencari objek Stok berdasarkan ID.
     * @return objek Stok jika ditemukan, null jika tidak ada.
     */
    public Stok cariStokBerdasarkanId(int id) {
        for (Stok s : listStok) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    // =============================================
    //   PROSES TRANSAKSI (WHITE-BOX TESTING TARGET)
    // =============================================

    /**
     * Memproses transaksi penjualan.
     * Cyclomatic Complexity = 3 (3 independent paths):
     *   Path 1: s == null           -> return null
     *   Path 2: s != null, kurangiStok gagal -> return null
     *   Path 3: s != null, kurangiStok sukses -> return Transaksi
     *
     * @param userId ID pengguna yang bertransaksi
     * @param stokId ID barang yang dibeli
     * @param qty    jumlah barang yang dibeli
     * @return objek Transaksi jika berhasil, null jika gagal
     */
    public Transaksi prosesTransaksi(int userId, int stokId, int qty) {
        Stok s = cariStokBerdasarkanId(stokId);
        if (s != null && s.kurangiStok(qty)) {
            Transaksi newTransaksi = new Transaksi(
                    listTransaksi.size() + 1,
                    userId,
                    stokId,
                    qty,
                    "20-05-2026"
            );
            listTransaksi.add(newTransaksi);
            return newTransaksi;
        }
        return null;
    }

    // =============================================
    //   LAPORAN
    // =============================================

    /**
     * Menampilkan seluruh data stok yang tersedia.
     */
    public void tampilkanSemuaStok() {
        if (listStok.isEmpty()) {
            System.out.println("[INFO] Tidak ada data stok.");
            return;
        }
        System.out.println("+-------+---------------------------+----------------+------------+");
        System.out.println("| ID    | Nama Barang               | Harga          | Jumlah     |");
        System.out.println("+-------+---------------------------+----------------+------------+");
        for (Stok s : listStok) {
            System.out.println(s);
        }
        System.out.println("+-------+---------------------------+----------------+------------+");
    }

    /**
     * Menampilkan laporan semua transaksi yang telah terjadi.
     */
    public void tampilkanLaporanPenjualan() {
        if (listTransaksi.isEmpty()) {
            System.out.println("[INFO] Belum ada transaksi yang tercatat.");
            return;
        }
        System.out.println("\n========== LAPORAN PENJUALAN ==========");
        System.out.printf("%-5s | %-8s | %-8s | %-5s | %-12s%n",
                "ID", "UserID", "StokID", "Qty", "Tanggal");
        System.out.println("-------+----------+----------+-------+--------------");
        for (Transaksi t : listTransaksi) {
            System.out.printf("%-5d | %-8d | %-8d | %-5d | %-12s%n",
                    t.getId(), t.getUserId(), t.getStokId(), t.getQty(), t.getTanggalTransaksi());
        }
        System.out.println("=======================================");
    }

    // --- Getters untuk keperluan testing ---
    public ArrayList<User> getListUsers() { return listUsers; }
    public ArrayList<Stok> getListStok() { return listStok; }
    public ArrayList<Transaksi> getListTransaksi() { return listTransaksi; }
}
