// Kelas Lingkaran, menyimpan data radius dan warna
public class Circle {

    private double radius;
    private String color;

    // Konstruktor default
    public Circle() {
        this(1.0, "merah");
    }

    // Konstruktor dengan parameter radius
    public Circle(double r) {
        this(r, "merah");
    }

    // Konstruktor dengan parameter radius dan warna
    public Circle(double r, String c) {
        this.radius = r;
        this.color = c;
    }

    // Akses radius
    public double ambilRadius() {
        return radius;
    }

    // Set radius baru
    public void ubahRadius(double r) {
        this.radius = r;
    }

    // Akses warna
    public String ambilWarna() {
        return color;
    }

    // Set warna baru
    public void ubahWarna(String c) {
        this.color = c;
    }

    // Hitung luas lingkaran
    public double luas() {
        return Math.PI * radius * radius;
    }

    // Override toString
    @Override
    public String toString() {
        return "Lingkaran [jari-jari=" + radius + ", warna=" + color + "]";
    }
}
