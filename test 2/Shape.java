// Kelas dasar untuk bentuk-bentuk geometri
public abstract class Shape {
    protected String warna;
    protected boolean terisi;

    // Konstruktor default
    public Shape() {
        this("putih", true);
    }

    // Konstruktor dengan parameter
    public Shape(String w, boolean t) {
        this.warna = w;
        this.terisi = t;
    }

    public String ambilWarna() {
        return warna;
    }

    public void ubahWarna(String w) {
        this.warna = w;
    }

    public boolean cekTerisi() {
        return terisi;
    }

    public void ubahTerisi(boolean t) {
        this.terisi = t;
    }

    // Method abstrak yang wajib diimplementasi
    public abstract double luas();
    public abstract double keliling();

    @Override
    public String toString() {
        return "Bentuk[warna=" + warna + ", terisi=" + terisi + "]";
    }
}
