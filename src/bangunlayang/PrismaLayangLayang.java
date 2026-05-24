/*
 * Class PrismaLayangLayang
 * Merepresentasikan prisma dengan alas berbentuk layang-layang.
 * Extends LayangLayang — mewarisi seluruh atribut dan method dari parent.
 * 
 * INHERITANCE: extends LayangLayang, keyword super digunakan.
 * OVERRIDING: menulis ulang method hitungVolume dan hitungLuasPermukaan.
 * PENDEKATAN KE-3 (PALING BENAR): menggunakan super.luas dan super.keliling
 *   → tidak menghitung ulang yang sudah dikerjakan parent!
 * OVERLOADING: method tanpa parameter dan dengan parameter.
 * ENCAPSULATION: atribut private (tinggiPrisma, volume, luasPermukaan).
 * 
 * Atribut yang diwarisi dari parent (LayangLayang → BangunDatar):
 *   diagonal1, diagonal2, sisiPendek, sisiPanjang (private di LayangLayang, akses via getter)
 *   luas, keliling (protected di BangunDatar, akses via super.luas / super.keliling)
 * 
 * Atribut tambahan: tinggiPrisma, volume, luasPermukaan (private)
 * 
 * Pemilik class: Kelompok 4 — IF C
 */
package bangunlayang;

public class PrismaLayangLayang extends LayangLayang {

    // === ENCAPSULATION: Atribut private ===
    private double tinggiPrisma;
    private double volume;
    private double luasPermukaan;

    // ====================================================================
    // OVERLOADING CONSTRUCTOR
    // ====================================================================

    /**
     * Constructor tanpa parameter (overloading).
     * Memanggil super() — constructor parent tanpa parameter.
     */
    public PrismaLayangLayang() {
        super();
        this.tinggiPrisma = 0;
        this.volume = 0;
        this.luasPermukaan = 0;
    }

    /**
     * Constructor dengan parameter (overloading).
     * Memanggil super(d1, d2, sp, lp) — parent sudah menghitung luas dan keliling.
     * Keyword super mengakses constructor milik parent class.
     */
    public PrismaLayangLayang(double diagonal1, double diagonal2,
                              double sisiPendek, double sisiPanjang,
                              double tinggiPrisma) {
        super(diagonal1, diagonal2, sisiPendek, sisiPanjang);
        // Setelah super(), atribut luas dan keliling sudah terisi oleh parent
        this.tinggiPrisma = tinggiPrisma;
        menghitungVolume();
        menghitungLuasPermukaan();
    }

    // ====================================================================
    // GETTER & SETTER (Encapsulation)
    // ====================================================================

    /** Getter: mengambil nilai tinggi prisma */
    public double getTinggiPrisma() { return this.tinggiPrisma; }
    /** Setter: mengubah nilai tinggi prisma */
    public void setTinggiPrisma(double tinggiPrisma) { this.tinggiPrisma = tinggiPrisma; }

    /** Getter: mengambil nilai volume yang sudah dihitung */
    public double getVolume() { return this.volume; }

    /** Getter: mengambil nilai luas permukaan yang sudah dihitung */
    public double getLuasPermukaan() { return this.luasPermukaan; }

    // ====================================================================
    // OVERRIDING + OVERLOADING menghitungVolume
    // ====================================================================

    /**
     * Menghitung volume prisma TANPA parameter.
     * OVERRIDING: menulis ulang method dari parent/BangunDatar.
     * 
     * ===== PENDEKATAN KE-3 (PALING BENAR sesuai PPT dosen) =====
     * Menggunakan super.luas — langsung mengakses atribut luas alas
     * yang sudah dihitung oleh parent class (LayangLayang).
     * TIDAK menghitung ulang luas alas!
     * 
     * Rumus: Volume Prisma = Luas Alas * Tinggi Prisma
     */
    @Override
    public double menghitungVolume() {
        // super.luas sudah dihitung oleh LayangLayang (parent), tinggal pakai
        this.volume = super.luas * this.tinggiPrisma;
        return this.volume; // return ATRIBUT
    }

    /**
     * Menghitung volume prisma DENGAN parameter tinggi (overloading).
     * Nilai tinggi dimasukkan dari luar lewat parameter.
     */
    @Override
    public double menghitungVolume(double tinggi) {
        this.volume = super.luas * tinggi;
        return this.volume;
    }

    // ====================================================================
    // OVERRIDING + OVERLOADING menghitungLuasPermukaan
    // ====================================================================

    /**
     * Menghitung luas permukaan prisma TANPA parameter.
     * OVERRIDING: menulis ulang method dari parent/BangunDatar.
     * 
     * Menggunakan super.luas dan super.keliling (PENDEKATAN KE-3!)
     * 
     * Rumus: Luas Permukaan Prisma = 2 * Luas Alas + Keliling Alas * Tinggi
     */
    @Override
    public double menghitungLuasPermukaan() {
        // super.luas dan super.keliling sudah dihitung parent, tinggal pakai
        this.luasPermukaan = 2 * super.luas
                           + super.keliling * this.tinggiPrisma;
        return this.luasPermukaan;
    }

    /**
     * Menghitung luas permukaan prisma DENGAN parameter tinggi (overloading).
     */
    @Override
    public double menghitungLuasPermukaan(double tinggi) {
        this.luasPermukaan = 2 * super.luas
                           + super.keliling * tinggi;
        return this.luasPermukaan;
    }

    // ====================================================================
    // OVERRIDING method lainnya
    // ====================================================================

    /** Mengembalikan jenis bangun (overriding dari parent) */
    @Override
    public String getJenis() {
        return "Prisma Layang-Layang";
    }

    /**
     * Menyusun data ke dalam baris tabel (overriding dari parent).
     * Menggunakan getter dari parent dan super.luas / super.keliling.
     */
    @Override
    public Object[] toRow(int no) {
        return new Object[]{
            no,
            getJenis(),
            String.format("%.2f", getDiagonal1()),     // getter parent
            String.format("%.2f", getDiagonal2()),     // getter parent
            String.format("%.2f", getSisiPendek()),    // getter parent
            String.format("%.2f", getSisiPanjang()),   // getter parent
            String.format("%.2f", super.luas),         // atribut parent
            String.format("%.2f", super.keliling),     // atribut parent
            String.format("%.2f", this.volume),        // atribut sendiri
            String.format("%.2f", this.luasPermukaan)  // atribut sendiri
        };
    }
}