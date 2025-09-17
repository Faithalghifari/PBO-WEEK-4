// Kelas Tabung, turunan dari Lingkaran
public class Cylinder extends Circle {

    private double tinggi;

    // Konstruktor default
    public Cylinder() {
        this(1.0, 1.0, "biru");
    }

    // Konstruktor dengan parameter tinggi
    public Cylinder(double t) {
        this(1.0, t, "biru");
    }

    // Konstruktor dengan parameter radius dan tinggi
    public Cylinder(double r, double t) {
        this(r, t, "biru");
    }

    // Konstruktor lengkap
    public Cylinder(double r, double t, String c) {
        super(r, c);
        this.tinggi = t;
    }

    // Akses tinggi
    public double ambilTinggi() {
        return tinggi;
    }

    // Set tinggi baru
    public void ubahTinggi(double t) {
        this.tinggi = t;
    }

    // Hitung volume tabung
    public double volume() {
        return luas() * tinggi; // luas lingkaran * tinggi
    }

    // Override toString
    @Override
    public String toString() {
        return "Tabung [radius=" + ambilRadius() +
               ", tinggi=" + tinggi +
               ", warna=" + ambilWarna() + "]";
    }
}
