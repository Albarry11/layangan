/*
 * Class LayangLayang
 * Bangun datar layang-layang, extends BangunDatar.
 *
 * Kelompok 4 - IF C
 *   Azarya Shalom Widura    / 123240232
 *   Albarry Hirzi Iskandar  / 123220209
 *   Muhammad Faiz            / 123240009
 *   Muhammad Wingga Tribaya  / 123240008
 */
package bangunlayang;

public class LayangLayang extends BangunDatar {

    private double diagonal1;
    private double diagonal2;
    private double sisiPendek;
    private double sisiPanjang;

    // constructor tanpa parameter
    public LayangLayang() {
        this.diagonal1 = 0;
        this.diagonal2 = 0;
        this.sisiPendek = 0;
        this.sisiPanjang = 0;
        this.luas = 0;
        this.keliling = 0;
    }

    // constructor dengan parameter, langsung hitung luas dan keliling
    public LayangLayang(double diagonal1, double diagonal2,
                        double sisiPendek, double sisiPanjang) {
        this.diagonal1 = diagonal1;
        this.diagonal2 = diagonal2;
        this.sisiPendek = sisiPendek;
        this.sisiPanjang = sisiPanjang;
        menghitungLuas();
        menghitungKeliling();
    }

    // getter dan setter
    public double getDiagonal1() { return this.diagonal1; }
    public void setDiagonal1(double diagonal1) { this.diagonal1 = diagonal1; }

    public double getDiagonal2() { return this.diagonal2; }
    public void setDiagonal2(double diagonal2) { this.diagonal2 = diagonal2; }

    public double getSisiPendek() { return this.sisiPendek; }
    public void setSisiPendek(double sisiPendek) { this.sisiPendek = sisiPendek; }

    public double getSisiPanjang() { return this.sisiPanjang; }
    public void setSisiPanjang(double sisiPanjang) { this.sisiPanjang = sisiPanjang; }

    // hitung luas tanpa parameter (pakai atribut yang sudah ada)
    @Override
    public double menghitungLuas() {
        this.luas = 0.5 * this.diagonal1 * this.diagonal2;
        return this.luas;
    }

    // hitung luas dengan parameter (overloading)
    @Override
    public double menghitungLuas(double d1, double d2) {
        this.luas = 0.5 * d1 * d2;
        return this.luas;
    }

    // hitung keliling tanpa parameter
    @Override
    public double menghitungKeliling() {
        this.keliling = 2 * (this.sisiPendek + this.sisiPanjang);
        return this.keliling;
    }

    // hitung keliling dengan parameter (overloading)
    @Override
    public double menghitungKeliling(double sisiA, double sisiB) {
        this.keliling = 2 * (sisiA + sisiB);
        return this.keliling;
    }

    @Override
    public String getJenis() {
        return "Layang-Layang";
    }

    // susun data jadi baris tabel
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
            "-",  // volume (ga ada, 2D)
            "-"   // luas permukaan (ga ada, 2D)
        };
    }
}