/**
 * Kelas Stok merepresentasikan barang yang tersedia di toko.
 */
public class Stok {
    private int id;
    private String namaBarang;
    private float harga;
    private int jumlahStok;

    public Stok(int id, String namaBarang, float harga, int jumlahStok) {
        this.id = id;
        this.namaBarang = namaBarang;
        this.harga = harga;
        this.jumlahStok = jumlahStok;
    }

    /**
     * Menambah stok baru (digunakan oleh TokoManager).
     */
    public void tambahStok(Stok data) {
        // Method ini dipanggil di level TokoManager; logika ada di sana.
        // Pada level objek, kita bisa update atribut dari data lain:
        this.namaBarang = data.namaBarang;
        this.harga = data.harga;
        this.jumlahStok += data.jumlahStok;
    }

    /**
     * Mengubah data stok dengan data baru.
     */
    public void ubahStok(int id, Stok data) {
        this.id = id;
        this.namaBarang = data.namaBarang;
        this.harga = data.harga;
        this.jumlahStok = data.jumlahStok;
    }

    /**
     * Menghapus stok (dikelola oleh TokoManager melalui list).
     */
    public void hapusStok(int id) {
        // Penghapusan dari list dikelola di TokoManager
        System.out.println("[INFO] Stok dengan ID " + id + " akan dihapus.");
    }

    /**
     * Mengurangi stok jika mencukupi.
     * @param qty jumlah yang ingin dikurangi
     * @return true jika stok mencukupi dan berhasil dikurangi, false jika tidak
     */
    public boolean kurangiStok(int qty) {
        if (jumlahStok >= qty) {
            jumlahStok -= qty;
            return true;
        }
        return false;
    }

    // --- Getters & Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }

    public float getHarga() { return harga; }
    public void setHarga(float harga) { this.harga = harga; }

    public int getJumlahStok() { return jumlahStok; }
    public void setJumlahStok(int jumlahStok) { this.jumlahStok = jumlahStok; }

    @Override
    public String toString() {
        return String.format("| %-5d | %-25s | Rp%-12.0f | %-10d |",
                id, namaBarang, harga, jumlahStok);
    }
}
