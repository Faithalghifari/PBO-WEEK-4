// Bujur sangkar, turunan dari Rectangle
public class Square extends Rectangle {

    public Square() {
        this(1.0, "biru", true);
    }

    public Square(double sisi) {
        this(sisi, "biru", true);
    }

    public Square(double sisi, String w, boolean t) {
        super(sisi, sisi, w, t);
    }

    public double ambilSisi() {
        return panjang; // sama saja panjang = lebar
    }

    public void ubahSisi(double sisi) {
        this.panjang = sisi;
        this.lebar = sisi;
    }

    @Override
    public void ubahPanjang(double p) {
        this.panjang = p;
        this.lebar = p;
    }

    @Override
    public void ubahLebar(double l) {
        this.lebar = l;
        this.panjang = l;
    }

    @Override
    public String toString() {
        return "BujurSangkar[sisi=" + panjang +
               ", warna=" + warna + ", terisi=" + terisi + "]";
    }
}
