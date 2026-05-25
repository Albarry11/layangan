/*
 * Abstract Class BangunDatar
 * Induk dari semua bangun, implements Geometri.
 * Atribut luas dan keliling protected supaya child bisa akses via super.
 * Kelompok 4 - IF C
 */
package bangunlayang;

public abstract class BangunDatar implements Geometri {

    // atribut hasil perhitungan (protected biar child bisa akses)
    protected double luas;
    protected double keliling;

    // getter
    public double getLuas() {
        return this.luas;
    }

    public double getKeliling() {
        return this.keliling;
    }

    // abstract method, wajib di-override subclass
    public abstract String getJenis();
    public abstract Object[] toRow(int no);

    // default volume dan luas permukaan = 0 (untuk bangun 2D)
    @Override
    public double menghitungVolume() {
        return 0;
    }

    @Override
    public double menghitungVolume(double tinggi) {
        return 0;
    }

    @Override
    public double menghitungLuasPermukaan() {
        return 0;
    }

    @Override
    public double menghitungLuasPermukaan(double tinggi) {
        return 0;
    }
}
