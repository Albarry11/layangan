/*
 * Class PrismaLayangLayang
 * Prisma dengan alas layang-layang, extends LayangLayang.
 * Pakai super.luas dan super.keliling untuk ambil hasil parent.
 * Kelompok 4 - IF C
 */
package bangunlayang;

public class PrismaLayangLayang extends LayangLayang {

    private double tinggiPrisma;
    private double volume;
    private double luasPermukaan;

    // constructor tanpa parameter
    public PrismaLayangLayang() {
        super();
        this.tinggiPrisma = 0;
        this.volume = 0;
        this.luasPermukaan = 0;
    }

    // constructor dengan parameter
    public PrismaLayangLayang(double diagonal1, double diagonal2,
                              double sisiPendek, double sisiPanjang,
                              double tinggiPrisma) {
        super(diagonal1, diagonal2, sisiPendek, sisiPanjang);
        // setelah super(), luas dan keliling sudah dihitung parent
        this.tinggiPrisma = tinggiPrisma;
        menghitungVolume();
        menghitungLuasPermukaan();
    }

    // getter dan setter
    public double getTinggiPrisma() { return this.tinggiPrisma; }
    public void setTinggiPrisma(double tinggiPrisma) { this.tinggiPrisma = tinggiPrisma; }
    public double getVolume() { return this.volume; }
    public double getLuasPermukaan() { return this.luasPermukaan; }

    // hitung volume prisma tanpa parameter
    // rumus: luas alas * tinggi prisma
    @Override
    public double menghitungVolume() {
        this.volume = super.luas * this.tinggiPrisma;
        return this.volume;
    }

    // hitung volume dengan parameter (overloading)
    @Override
    public double menghitungVolume(double tinggi) {
        this.volume = super.luas * tinggi;
        return this.volume;
    }

    // hitung luas permukaan prisma tanpa parameter
    // rumus: 2 * luas alas + keliling * tinggi
    @Override
    public double menghitungLuasPermukaan() {
        this.luasPermukaan = 2 * super.luas
                           + super.keliling * this.tinggiPrisma;
        return this.luasPermukaan;
    }

    // hitung luas permukaan dengan parameter (overloading)
    @Override
    public double menghitungLuasPermukaan(double tinggi) {
        this.luasPermukaan = 2 * super.luas
                           + super.keliling * tinggi;
        return this.luasPermukaan;
    }

    @Override
    public String getJenis() {
        return "Prisma Layang-Layang";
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