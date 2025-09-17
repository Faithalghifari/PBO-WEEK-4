// Lingkaran, turunan dari Shape
public class Circle extends Shape {
    private double jari2;

    public Circle() {
        this(1.0, "hitam", false);
    }

    public Circle(double r) {
        this(r, "hitam", false);
    }

    public Circle(double r, String w, boolean t) {
        super(w, t);
        this.jari2 = r;
    }

    public double ambilJari2() {
        return jari2;
    }

    public void ubahJari2(double r) {
        this.jari2 = r;
    }

    @Override
    public double luas() {
        return Math.PI * jari2 * jari2;
    }

    @Override
    public double keliling() {
        return 2 * Math.PI * jari2;
    }

    @Override
    public String toString() {
        return "Lingkaran[jari-jari=" + jari2 + ", warna=" + warna + ", terisi=" + terisi + "]";
    }
}
