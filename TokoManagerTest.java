import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Kelas pengujian unit (JUnit 5) untuk method prosesTransaksi() di kelas TokoManager.
 *
 * METHOD YANG DIUJI:
 *   public Transaksi prosesTransaksi(int userId, int stokId, int qty)
 *
 * ANALISIS CYCLOMATIC COMPLEXITY (CC = 3):
 *   Kondisi: if (s != null && s.kurangiStok(qty))
 *   - Short-circuit evaluation menghasilkan 3 independent paths:
 *     Path 1: s == null                              -> evaluasi berhenti, return null
 *     Path 2: s != null, tapi kurangiStok(qty) false -> return null
 *     Path 3: s != null, dan kurangiStok(qty) true   -> buat & return Transaksi
 *
 * CONTROL FLOW GRAPH (CFG):
 *
 *   [START]
 *      |
 *      v
 *   [cariStokBerdasarkanId(stokId)]
 *      |
 *      v
 *   [s != null?] ---NO---> [return null]  (Path 1)
 *      | YES
 *      v
 *   [s.kurangiStok(qty)?] ---NO---> [return null]  (Path 2)
 *      | YES
 *      v
 *   [buat Transaksi, tambah ke list]
 *      |
 *      v
 *   [return newTransaksi]  (Path 3)
 *      |
 *      v
 *   [END]
 */
class TokoManagerTest {

    // Objek yang akan digunakan di semua test case
    private TokoManager tokoManager;

    /**
     * Method setup() dijalankan SEBELUM setiap test (@BeforeEach).
     * Tujuannya: memastikan setiap test berjalan dengan data yang bersih dan terisolasi.
     * Data dari satu test tidak akan "mencemari" test berikutnya.
     */
    @BeforeEach
    void setUp() {
        // Buat instance baru TokoManager untuk setiap test
        tokoManager = new TokoManager();

        // Siapkan data user dummy
        User userDummy = new User(1, "admin_test", "pass123");
        tokoManager.tambahUser(userDummy);

        // Siapkan data stok dummy dengan stok yang cukup (10 buah)
        Stok stokDummy = new Stok(101, "Barang Test", 50000f, 10);
        tokoManager.tambahStok(stokDummy);
    }

    // =============================================
    //   TC-01: Path 1 - Stok Tidak Ditemukan
    // =============================================

    /**
     * [TC-01] Menguji jalur PATH 1: Stok/Barang tidak ditemukan (s == null).
     *
     * KONDISI: stokId yang diberikan (999) tidak ada di dalam listStok.
     * EKSPEKTASI: method prosesTransaksi() harus mengembalikan null karena
     *             short-circuit evaluation berhenti saat s == null (kondisi pertama false).
     * VERIFIKASI TAMBAHAN: Tidak ada transaksi baru yang masuk ke listTransaksi.
     */
    @Test
    void testProsesTransaksi_StokTidakDitemukan_ShouldReturnNull() {
        // ARRANGE
        int userId = 1;
        int stokIdTidakAda = 999; // ID ini tidak ada di setup()
        int qty = 5;

        // ACT
        Transaksi hasil = tokoManager.prosesTransaksi(userId, stokIdTidakAda, qty);

        // ASSERT
        assertNull(hasil, "Harus mengembalikan null karena stok dengan ID 999 tidak ada");
        assertEquals(0, tokoManager.getListTransaksi().size(),
                "Jumlah transaksi harus tetap 0 karena tidak ada transaksi yang berhasil");
    }

    // =============================================
    //   TC-02: Path 2 - Stok Ada, Tapi Tidak Mencukupi
    // =============================================

    /**
     * [TC-02] Menguji jalur PATH 2: Stok ditemukan (s != null), tetapi
     *         jumlah yang diminta MELEBIHI stok yang tersedia (kurangiStok() false).
     *
     * KONDISI: stok yang tersedia hanya 10, namun qty yang diminta adalah 25.
     * EKSPEKTASI: method prosesTransaksi() harus mengembalikan null karena
     *             s.kurangiStok(qty) mengembalikan false (stok tidak cukup).
     * VERIFIKASI TAMBAHAN: Jumlah stok tidak berubah (masih 10) karena kurangiStok gagal.
     */
    @Test
    void testProsesTransaksi_StokTidakCukup_ShouldReturnNull() {
        // ARRANGE
        int userId = 1;
        int stokId = 101;     // ID ini ADA di setup()
        int qtyMelebihi = 25; // Stok hanya 10, tapi minta 25

        // ACT
        Transaksi hasil = tokoManager.prosesTransaksi(userId, stokId, qtyMelebihi);

        // ASSERT
        assertNull(hasil, "Harus mengembalikan null karena stok tidak mencukupi (10 < 25)");

        // Verifikasi stok tidak berubah karena transaksi gagal
        Stok stokSetelah = tokoManager.cariStokBerdasarkanId(stokId);
        assertEquals(10, stokSetelah.getJumlahStok(),
                "Jumlah stok harus tetap 10 karena kurangiStok() harus sudah rollback/tidak dieksekusi");

        // Verifikasi tidak ada transaksi yang tersimpan
        assertEquals(0, tokoManager.getListTransaksi().size(),
                "Jumlah transaksi harus tetap 0 karena transaksi gagal");
    }

    // =============================================
    //   TC-03: Path 3 - Transaksi Berhasil
    // =============================================

    /**
     * [TC-03] Menguji jalur PATH 3 (HAPPY PATH): Stok ditemukan (s != null)
     *         DAN stok mencukupi (kurangiStok() true) -> Transaksi berhasil dibuat.
     *
     * KONDISI: stok tersedia 10, qty yang diminta hanya 3.
     * EKSPEKTASI: method prosesTransaksi() harus mengembalikan objek Transaksi yang valid.
     * VERIFIKASI TAMBAHAN:
     *   - Objek Transaksi tidak null.
     *   - Atribut transaksi sesuai input (userId, stokId, qty).
     *   - Jumlah stok berkurang sesuai (dari 10 menjadi 7).
     *   - Transaksi tersimpan di listTransaksi (size = 1).
     */
    @Test
    void testProsesTransaksi_BerhasilSemua_ShouldReturnTransaksiDanKurangiStok() {
        // ARRANGE
        int userId = 1;
        int stokId = 101; // Ada di setup()
        int qty = 3;      // Stok ada 10, minta 3 -> cukup

        // ACT
        Transaksi hasil = tokoManager.prosesTransaksi(userId, stokId, qty);

        // ASSERT - Objek transaksi harus berhasil dibuat (tidak null)
        assertNotNull(hasil, "Objek Transaksi harus tidak null saat transaksi sukses");

        // Verifikasi data transaksi sesuai input
        assertEquals(userId, hasil.getUserId(), "userId pada transaksi harus sesuai");
        assertEquals(stokId, hasil.getStokId(), "stokId pada transaksi harus sesuai");
        assertEquals(qty, hasil.getQty(), "qty pada transaksi harus sesuai");
        assertEquals("20-05-2026", hasil.getTanggalTransaksi(), "Tanggal transaksi harus '20-05-2026'");

        // Verifikasi stok berkurang: 10 - 3 = 7
        Stok stokSetelah = tokoManager.cariStokBerdasarkanId(stokId);
        assertEquals(7, stokSetelah.getJumlahStok(),
                "Stok harus berkurang dari 10 menjadi 7 setelah transaksi qty=3");

        // Verifikasi transaksi tersimpan di list
        assertEquals(1, tokoManager.getListTransaksi().size(),
                "listTransaksi harus berisi tepat 1 transaksi setelah satu transaksi sukses");
    }
}
