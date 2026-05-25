/*
 * Class LimasLayangLayang
 * Limas dengan alas layang-layang, extends LayangLayang.
 * Pakai super.luas dan super.keliling untuk ambil hasil parent.
 * Kelompok 4 - IF C
 */
package bangunlayang;

public class LimasLayangLayang extends LayangLayang {

    private double tinggi;
    private double volume;
    private double luasPermukaan;

    // constructor tanpa parameter
    public LimasLayangLayang() {
        super();
        this.tinggi = 0;
        this.volume = 0;
        this.luasPermukaan = 0;
    }

    // constructor dengan parameter
    public LimasLayangLayang(double diagonal1, double diagonal2,
                             double sisiPendek, double sisiPanjang,
                             double tinggi) {
        super(diagonal1, diagonal2, sisiPendek, sisiPanjang);
        // setelah super(), luas dan keliling sudah dihitung parent
        this.tinggi = tinggi;
        menghitungVolume();
        menghitungLuasPermukaan();
    }

    // getter dan setter
    public double getTinggi() { return this.tinggi; }
    public void setTinggi(double tinggi) { this.tinggi = tinggi; }
    public double getVolume() { return this.volume; }
    public double getLuasPermukaan() { return this.luasPermukaan; }

    // hitung volume limas tanpa parameter
    // rumus: 1/3 * luas alas * tinggi
    @Override
    public double menghitungVolume() {
        this.volume = (1.0 / 3.0) * super.luas * this.tinggi;
        return this.volume;
    }

    // hitung volume dengan parameter (overloading)
    @Override
    public double menghitungVolume(double tinggi) {
        this.volume = (1.0 / 3.0) * super.luas * tinggi;
        return this.volume;
    }

    // hitung luas permukaan limas tanpa parameter
    // rumus: luas alas + 1/2 * keliling * tinggi miring
    @Override
    public double menghitungLuasPermukaan() {
        double apothem = 0;
        if (super.keliling > 0) {
            apothem = 2.0 * super.luas / super.keliling;
        }
        double tinggiMiring = Math.sqrt(this.tinggi * this.tinggi
                                        + apothem * apothem);
        this.luasPermukaan = super.luas
                           + 0.5 * super.keliling * tinggiMiring;
        return this.luasPermukaan;
    }

    // hitung luas permukaan dengan parameter (overloading)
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

    @Override
    public String getJenis() {
        return "Limas Layang-Layang";
    }

    @Override
    public Object[] toRow(int no) {
        return new Object[]{
            no,
            getJenis(),
            String.format("%.2f", getDiagonal1()),
            String.format("%.2f", getDiagonal2()),
            String.format("%.2f", getSisiPendek()),
            String.format("%.2f", getSisiPanjang()),
            String.format("%.2f", super.luas),
            String.format("%.2f", super.keliling),
            String.format("%.2f", this.volume),
            String.format("%.2f", this.luasPermukaan)
        };
    }
}
