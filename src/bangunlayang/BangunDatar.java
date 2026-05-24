/*
 * Abstract Class BangunDatar
 * Root/induk dari semua bangun dalam project ini.
 * Tidak bisa diinstansiasi karena terlalu umum/heterogen.
 * 
 * Implements interface Geometri.
 * Menyimpan atribut hasil perhitungan (luas, keliling) sebagai protected
 * agar child class bisa mengakses lewat super.luas / super.keliling
 * (Pendekatan ke-3 — paling benar menurut PPT dosen).
 * 
 * Catatan evaluasi: "Abstract class-nya cukup 1 saja untuk seluruh project"
 * Referensi: PPT "5 Abstract Class dan Interface"
 */
package bangunlayang;

public abstract class BangunDatar implements Geometri {

    // === Atribut hasil perhitungan ===
    // Protected agar child class bisa akses lewat super.luas, super.keliling
    // (sesuai pendekatan ke-3 di PPT: super.kelilingLingkaran, super.luasLingkaran)
    protected double luas;
    protected double keliling;

    // === Getter untuk atribut hasil perhitungan ===
    /** Mengambil nilai luas yang sudah dihitung */
    public double getLuas() {
        return this.luas;
    }

    /** Mengambil nilai keliling yang sudah dihitung */
    public double getKeliling() {
        return this.keliling;
    }

    // === Abstract method — wajib di-override oleh subclass ===
    /** Mengembalikan jenis/nama bangun */
    public abstract String getJenis();

    /** Menyusun data ke dalam baris tabel untuk JTable */
    public abstract Object[] toRow(int no);

    // === Default implementasi untuk bangun 2D ===
    // Volume dan luas permukaan = 0 untuk bangun datar (2D)
    // Child class 3D akan meng-override method ini

    /** Volume default 0 untuk bangun 2D (tanpa parameter) */
    @Override
    public double menghitungVolume() {
        return 0;
    }

    /** Volume default 0 untuk bangun 2D (dengan parameter — overloading) */
    @Override
    public double menghitungVolume(double tinggi) {
        return 0;
    }

    /** Luas permukaan default 0 untuk bangun 2D (tanpa parameter) */
    @Override
    public double menghitungLuasPermukaan() {
        return 0;
    }

    /** Luas permukaan default 0 untuk bangun 2D (dengan parameter — overloading) */
    @Override
    public double menghitungLuasPermukaan(double tinggi) {
        return 0;
    }
}
