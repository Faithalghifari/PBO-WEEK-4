// Program uji untuk kelas Lingkaran dan Tabung
public class TestCylinder {
    public static void main(String[] args) {

        // Buat tabung default
        Cylinder c1 = new Cylinder();
        System.out.println(c1);
        System.out.println("Volume tabung 1: " + c1.volume());

        // Buat tabung dengan tinggi tertentu
        Cylinder c2 = new Cylinder(5.0);
        System.out.println(c2);
        System.out.println("Volume tabung 2: " + c2.volume());

        // Buat tabung dengan radius dan tinggi tertentu
        Cylinder c3 = new Cylinder(2.5, 8.0);
        System.out.println(c3);
        System.out.println("Volume tabung 3: " + c3.volume());

        // Buat tabung dengan radius, tinggi, dan warna tertentu
        Cylinder c4 = new Cylinder(3.0, 10.0, "hijau");
        System.out.println(c4);
        System.out.println("Volume tabung 4: " + c4.volume());
    }
}
// ! compile : javac *.java ; java TestCylinder
