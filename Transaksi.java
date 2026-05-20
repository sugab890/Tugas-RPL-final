/**
 * Kelas Transaksi merepresentasikan satu pesanan/penjualan yang terjadi.
 */
public class Transaksi {
    private int id;
    private int userId;
    private int stokId;
    private int qty;
    private String tanggalTransaksi;

    public Transaksi(int id, int userId, int stokId, int qty, String tanggalTransaksi) {
        this.id = id;
        this.userId = userId;
        this.stokId = stokId;
        this.qty = qty;
        this.tanggalTransaksi = tanggalTransaksi;
    }

    /**
     * Menampilkan struk/data detail transaksi ke konsol.
     * @param namaBarang nama barang yang dibeli (dari data Stok)
     * @param hargaSatuan harga satuan barang
     * @param namaUser nama user yang melakukan transaksi
     */
    public void tampilkanStruk(String namaBarang, float hargaSatuan, String namaUser) {
        float totalHarga = hargaSatuan * qty;
        System.out.println("============================================");
        System.out.println("         STRUK TRANSAKSI TOKO KAMI         ");
        System.out.println("============================================");
        System.out.printf("  No. Transaksi : %d%n", id);
        System.out.printf("  Tanggal       : %s%n", tanggalTransaksi);
        System.out.printf("  Kasir         : %s%n", namaUser);
        System.out.println("--------------------------------------------");
        System.out.printf("  Barang        : %s%n", namaBarang);
        System.out.printf("  ID Stok       : %d%n", stokId);
        System.out.printf("  Jumlah        : %d pcs%n", qty);
        System.out.printf("  Harga Satuan  : Rp%.0f%n", hargaSatuan);
        System.out.println("--------------------------------------------");
        System.out.printf("  TOTAL         : Rp%.0f%n", totalHarga);
        System.out.println("============================================");
    }

    // --- Getters ---
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getStokId() { return stokId; }
    public int getQty() { return qty; }
    public String getTanggalTransaksi() { return tanggalTransaksi; }
}
