/*
 * Interface Geometri
 * Kontrak method perhitungan geometri.
 * Kelompok 4 - IF C
 */
package bangunlayang;

interface Geometri {

    // menghitungLuas (overloading: tanpa dan dengan parameter)
    public double menghitungLuas();
    public double menghitungLuas(double a, double b);

    // menghitungKeliling
    public double menghitungKeliling();
    public double menghitungKeliling(double a, double b);

    // menghitungVolume
    public double menghitungVolume();
    public double menghitungVolume(double tinggi);

    // menghitungLuasPermukaan
    public double menghitungLuasPermukaan();
    public double menghitungLuasPermukaan(double tinggi);
}
