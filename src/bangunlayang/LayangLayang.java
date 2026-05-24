/*
 * Class LayangLayang
 * Merepresentasikan bangun datar layang-layang.
 * Extends BangunDatar (abstract class).
 * 
 * ENCAPSULATION: Atribut private, akses lewat getter/setter.
 * OVERLOADING: Constructor dan method ada 2 versi (tanpa & dengan parameter).
 * INHERITANCE: extends BangunDatar, mewarisi atribut luas dan keliling.
 * 
 * Atribut: diagonal1, diagonal2, sisiPendek, sisiPanjang (private)
 *          luas, keliling (protected, diwarisi dari BangunDatar)
 * 
 * Pemilik class: Kelompok 4 — IF C
 *   Azarya Shalom Widura    / 123240232
 *   Albarry Hirzi Iskandar  / 123220209
 *   Muhammad Faiz            / 123240009
 *   Muhammad Wingga Tribaya  / 123240008
 */
package bangunlayang;

public class LayangLayang extends BangunDatar {

    // === ENCAPSULATION: Atribut private ===
    // Tidak bisa diubah sembarangan dari luar, harus lewat getter/setter
    private double diagonal1;
    private double diagonal2;
    private double sisiPendek;
    private double sisiPanjang;

    // ====================================================================
    // OVERLOADING CONSTRUCTOR: 2 constructor dengan jumlah parameter berbeda
    // ====================================================================

    /**
     * Constructor tanpa parameter (overloading).
     * Menggunakan nilai default 0 untuk semua atribut.
     * Tidak pakai parameter = nilai tidak diubah.
     */
    public LayangLayang() {
        this.diagonal1 = 0;
        this.diagonal2 = 0;
        this.sisiPendek = 0;
        this.sisiPanjang = 0;
        this.luas = 0;
        this.keliling = 0;
    }

    /**
     * Constructor dengan parameter (overloading).
     * Pakai parameter = nilai diubah dari luar.
     * Langsung menghitung luas dan keliling, disimpan ke atribut.
     */
    public LayangLayang(double diagonal1, double diagonal2,
                        double sisiPendek, double sisiPanjang) {
        this.diagonal1 = diagonal1;
        this.diagonal2 = diagonal2;
        this.sisiPendek = sisiPendek;
        this.sisiPanjang = sisiPanjang;
        // Hitung dan simpan ke atribut (bukan dibuang!)
        menghitungLuas();
        menghitungKeliling();
    }

    // ====================================================================
    // GETTER & SETTER (Encapsulation)
    // Cara mengakses atribut private dari luar class
    // ====================================================================

    /** Getter: mengambil nilai diagonal 1 */
    public double getDiagonal1() { return this.diagonal1; }
    /** Setter: mengubah nilai diagonal 1 */
    public void setDiagonal1(double diagonal1) { this.diagonal1 = diagonal1; }

    /** Getter: mengambil nilai diagonal 2 */
    public double getDiagonal2() { return this.diagonal2; }
    /** Setter: mengubah nilai diagonal 2 */
    public void setDiagonal2(double diagonal2) { this.diagonal2 = diagonal2; }

    /** Getter: mengambil nilai sisi pendek */
    public double getSisiPendek() { return this.sisiPendek; }
    /** Setter: mengubah nilai sisi pendek */
    public void setSisiPendek(double sisiPendek) { this.sisiPendek = sisiPendek; }

    /** Getter: mengambil nilai sisi panjang */
    public double getSisiPanjang() { return this.sisiPanjang; }
    /** Setter: mengubah nilai sisi panjang */
    public void setSisiPanjang(double sisiPanjang) { this.sisiPanjang = sisiPanjang; }

    // ====================================================================
    // OVERLOADING menghitungLuas: 2 versi method dengan nama sama
    // ====================================================================

    /**
     * Menghitung luas layang-layang TANPA parameter.
     * Menggunakan atribut diagonal1 dan diagonal2 yang sudah ada.
     * Rumus: Luas = 1/2 * d1 * d2
     * PENTING: Hasil disimpan ke atribut 'luas', lalu return ATRIBUT (bukan rumus!)
     */
    @Override
    public double menghitungLuas() {
        this.luas = 0.5 * this.diagonal1 * this.diagonal2;
        return this.luas; // return ATRIBUT, bukan return rumus langsung
    }

    /**
     * Menghitung luas layang-layang DENGAN parameter (overloading).
     * Nilai diagonal dimasukkan dari luar lewat parameter.
     * Catatan: kalau mau mengubah nilai, masukkan lewat parameter (sesuai PPT).
     */
    @Override
    public double menghitungLuas(double d1, double d2) {
        this.luas = 0.5 * d1 * d2;
        return this.luas;
    }

    // ====================================================================
    // OVERLOADING menghitungKeliling: 2 versi method dengan nama sama
    // ====================================================================

    /**
     * Menghitung keliling layang-layang TANPA parameter.
     * Rumus: Keliling = 2 * (sisiPendek + sisiPanjang)
     * Hasil disimpan ke atribut 'keliling'.
     */
    @Override
    public double menghitungKeliling() {
        this.keliling = 2 * (this.sisiPendek + this.sisiPanjang);
        return this.keliling;
    }

    /**
     * Menghitung keliling layang-layang DENGAN parameter (overloading).
     * Nilai sisi dimasukkan dari luar lewat parameter.
     */
    @Override
    public double menghitungKeliling(double sisiA, double sisiB) {
        this.keliling = 2 * (sisiA + sisiB);
        return this.keliling;
    }

    // ====================================================================
    // Method lainnya
    // ====================================================================

    /** Mengembalikan jenis/nama bangun */
    @Override
    public String getJenis() {
        return "Layang-Layang";
    }

    /**
     * Menyusun data ke dalam baris tabel untuk JTable.
     * Kolom: No, Jenis, D1, D2, SisiPendek, SisiPanjang, Luas, Keliling, Volume, LuasPermukaan
     * Volume dan Luas Permukaan = "-" karena ini bangun 2D.
     */
    @Override
    public Object[] toRow(int no) {
        return new Object[]{
            no,
            getJenis(),
            String.format("%.2f", this.diagonal1),
            String.format("%.2f", this.diagonal2),
            String.format("%.2f", this.sisiPendek),
            String.format("%.2f", this.sisiPanjang),
            String.format("%.2f", this.luas),
            String.format("%.2f", this.keliling),
            "-",  // Volume: tidak ada untuk 2D
            "-"   // Luas Permukaan: tidak ada untuk 2D
        };
    }
}