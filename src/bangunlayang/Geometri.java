/*
 * Interface Geometri
 * Mendefinisikan method-method perhitungan geometri yang wajib diimplementasikan.
 * 
 * OVERLOADING terlihat di sini:
 * Setiap method ada 2 versi — tanpa parameter (pakai atribut default)
 * dan dengan parameter (nilai bisa diubah dari luar).
 * 
 * Referensi: PPT "3.1 Struktur OOP (bagian kedua)" slide 5
 */
package bangunlayang;

interface Geometri {

    // === Overloading menghitungLuas ===
    /** Menghitung luas tanpa parameter (menggunakan atribut yang sudah ada) */
    public double menghitungLuas();
    /** Menghitung luas dengan parameter (overloading — nilai dari luar) */
    public double menghitungLuas(double a, double b);

    // === Overloading menghitungKeliling ===
    /** Menghitung keliling tanpa parameter */
    public double menghitungKeliling();
    /** Menghitung keliling dengan parameter (overloading) */
    public double menghitungKeliling(double a, double b);

    // === Overloading menghitungVolume ===
    /** Menghitung volume tanpa parameter */
    public double menghitungVolume();
    /** Menghitung volume dengan parameter tinggi (overloading) */
    public double menghitungVolume(double tinggi);

    // === Overloading menghitungLuasPermukaan ===
    /** Menghitung luas permukaan tanpa parameter */
    public double menghitungLuasPermukaan();
    /** Menghitung luas permukaan dengan parameter tinggi (overloading) */
    public double menghitungLuasPermukaan(double tinggi);
}
