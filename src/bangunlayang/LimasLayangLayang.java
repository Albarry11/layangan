/*
 * Class LimasLayangLayang
 * Merepresentasikan limas dengan alas berbentuk layang-layang.
 * Extends LayangLayang — mewarisi seluruh atribut dan method dari parent.
 * 
 * INHERITANCE: extends LayangLayang, keyword super digunakan.
 * OVERRIDING: menulis ulang method hitungVolume dan hitungLuasPermukaan.
 * PENDEKATAN KE-3 (PALING BENAR): menggunakan super.luas dan super.keliling
 *   → tidak menghitung ulang yang sudah dikerjakan parent!
 * OVERLOADING: method tanpa parameter dan dengan parameter.
 * ENCAPSULATION: atribut private (tinggi, volume, luasPermukaan).
 * 
 * Atribut yang diwarisi dari parent (LayangLayang → BangunDatar):
 *   diagonal1, diagonal2, sisiPendek, sisiPanjang (private di LayangLayang, akses via getter)
 *   luas, keliling (protected di BangunDatar, akses via super.luas / super.keliling)
 * 
 * Atribut tambahan: tinggi, volume, luasPermukaan (private)
 * 
 * Pemilik class: Kelompok 4 — IF C
 */
package bangunlayang;

public class LimasLayangLayang extends LayangLayang {

    // === ENCAPSULATION: Atribut private ===
    private double tinggi;
    private double volume;
    private double luasPermukaan;

    // ====================================================================
    // OVERLOADING CONSTRUCTOR
    // ====================================================================

    /**
     * Constructor tanpa parameter (overloading).
     * Memanggil super() — constructor tanpa parameter milik LayangLayang.
     */
    public LimasLayangLayang() {
        super(); // memanggil constructor parent tanpa parameter
        this.tinggi = 0;
        this.volume = 0;
        this.luasPermukaan = 0;
    }

    /**
     * Constructor dengan parameter (overloading).
     * Memanggil super(d1, d2, sp, lp) — constructor parent yang menghitung
     * luas dan keliling, lalu menyimpannya ke atribut.
     * Keyword super digunakan untuk mengakses constructor milik parent class.
     */
    public LimasLayangLayang(double diagonal1, double diagonal2,
                             double sisiPendek, double sisiPanjang,
                             double tinggi) {
        super(diagonal1, diagonal2, sisiPendek, sisiPanjang);
        // Setelah super(), atribut luas dan keliling sudah terisi oleh parent
        this.tinggi = tinggi;
        // Hitung volume dan luas permukaan, simpan ke atribut
        menghitungVolume();
        menghitungLuasPermukaan();
    }

    // ====================================================================
    // GETTER & SETTER (Encapsulation)
    // ====================================================================

    /** Getter: mengambil nilai tinggi limas */
    public double getTinggi() { return this.tinggi; }
    /** Setter: mengubah nilai tinggi limas */
    public void setTinggi(double tinggi) { this.tinggi = tinggi; }

    /** Getter: mengambil nilai volume yang sudah dihitung */
    public double getVolume() { return this.volume; }

    /** Getter: mengambil nilai luas permukaan yang sudah dihitung */
    public double getLuasPermukaan() { return this.luasPermukaan; }

    // ====================================================================
    // OVERRIDING + OVERLOADING menghitungVolume
    // ====================================================================

    /**
     * Menghitung volume limas TANPA parameter.
     * OVERRIDING: menulis ulang method dari parent/BangunDatar.
     * 
     * ===== PENDEKATAN KE-3 (PALING BENAR sesuai PPT dosen) =====
     * Menggunakan super.luas — langsung mengakses atribut yang sudah
     * dihitung oleh parent class. TIDAK menghitung ulang luas alas!
     * Ini sesuai prinsip PBO: apa yang sudah dikerjakan parent,
     * tidak perlu dikerjakan lagi di child.
     * 
     * Rumus: Volume Limas = 1/3 * Luas Alas * Tinggi
     */
    @Override
    public double menghitungVolume() {
        // super.luas = atribut luas yang sudah dihitung oleh LayangLayang (parent)
        this.volume = (1.0 / 3.0) * super.luas * this.tinggi;
        return this.volume; // return ATRIBUT
    }

    /**
     * Menghitung volume limas DENGAN parameter tinggi (overloading).
     * Nilai tinggi dimasukkan dari luar, bukan dari atribut.
     */
    @Override
    public double menghitungVolume(double tinggi) {
        this.volume = (1.0 / 3.0) * super.luas * tinggi;
        return this.volume;
    }

    // ====================================================================
    // OVERRIDING + OVERLOADING menghitungLuasPermukaan
    // ====================================================================

    /**
     * Menghitung luas permukaan limas TANPA parameter.
     * OVERRIDING: menulis ulang method dari parent/BangunDatar.
     * 
     * Menggunakan super.luas dan super.keliling (PENDEKATAN KE-3!)
     * 
     * Rumus (disederhanakan):
     *   Luas Permukaan = Luas Alas + 1/2 * Keliling Alas * Tinggi Miring
     *   Tinggi Miring = sqrt(tinggi^2 + apothem^2)
     *   Apothem (jarak pusat ke sisi) = 2 * Luas / Keliling
     */
    @Override
    public double menghitungLuasPermukaan() {
        // Hitung apothem dari atribut parent (super.luas dan super.keliling)
        double apothem = 0;
        if (super.keliling > 0) {
            apothem = 2.0 * super.luas / super.keliling;
        }
        // Hitung tinggi miring (jarak puncak limas ke titik tengah sisi alas)
        double tinggiMiring = Math.sqrt(this.tinggi * this.tinggi
                                        + apothem * apothem);
        // Luas permukaan = luas alas + luas selimut
        this.luasPermukaan = super.luas
                           + 0.5 * super.keliling * tinggiMiring;
        return this.luasPermukaan;
    }

    /**
     * Menghitung luas permukaan limas DENGAN parameter tinggi (overloading).
     */
    @Override
    public double menghitungLuasPermukaan(double tinggi) {
        double apothem = 0;
        if (super.keliling > 0) {
            apothem = 2.0 * super.luas / super.keliling;
        }
        double tinggiMiring = Math.sqrt(tinggi * tinggi + apothem * apothem);
        this.luasPermukaan = super.luas
                           + 0.5 * super.keliling * tinggiMiring;
        return this.luasPermukaan;
    }

    // ====================================================================
    // OVERRIDING method lainnya
    // ====================================================================

    /** Mengembalikan jenis bangun (overriding dari parent) */
    @Override
    public String getJenis() {
        return "Limas Layang-Layang";
    }

    /**
     * Menyusun data ke dalam baris tabel (overriding dari parent).
     * Menggunakan getter dari parent untuk atribut private parent,
     * dan super.luas / super.keliling untuk atribut protected.
     */
    @Override
    public Object[] toRow(int no) {
        return new Object[]{
            no,
            getJenis(),
            String.format("%.2f", getDiagonal1()),     // getter parent (inherited)
            String.format("%.2f", getDiagonal2()),     // getter parent (inherited)
            String.format("%.2f", getSisiPendek()),    // getter parent (inherited)
            String.format("%.2f", getSisiPanjang()),   // getter parent (inherited)
            String.format("%.2f", super.luas),         // atribut protected dari parent
            String.format("%.2f", super.keliling),     // atribut protected dari parent
            String.format("%.2f", this.volume),        // atribut sendiri
            String.format("%.2f", this.luasPermukaan)  // atribut sendiri
        };
    }
}
