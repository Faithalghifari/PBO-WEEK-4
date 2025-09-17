// Persegi panjang, turunan dari Shape
public class Rectangle extends Shape {
    protected double panjang;
    protected double lebar;

    public Rectangle() {
        this(1.0, 1.0, "abu-abu", true);
    }

    public Rectangle(double p, double l) {
        this(p, l, "abu-abu", true);
    }

    public Rectangle(double p, double l, String w, boolean t) {
        super(w, t);
        this.panjang = p;
        this.lebar = l;
    }

    public double ambilPanjang() {
        return panjang;
    }

    public void ubahPanjang(double p) {
        this.panjang = p;
    }

    public double ambilLebar() {
        return lebar;
    }

    public void ubahLebar(double l) {
        this.lebar = l;
    }

    @Override
    public double luas() {
        return panjang * lebar;
    }

    @Override
    public double keliling() {
        return 2 * (panjang + lebar);
    }

    @Override
    public String toString() {
        return "PersegiPanjang[panjang=" + panjang + ", lebar=" + lebar +
               ", warna=" + warna + ", terisi=" + terisi + "]";
    }
}
