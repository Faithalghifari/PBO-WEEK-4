// Program pengujian untuk kelas Shape dan turunannya
public class TestShape {
    public static void main(String[] args) {

        Shape s1 = new Circle(3.5, "merah", false);
        System.out.println(s1);
        System.out.println("Luas: " + s1.luas());
        System.out.println("Keliling: " + s1.keliling());

        Shape s2 = new Rectangle(2.0, 4.0, "kuning", true);
        System.out.println(s2);
        System.out.println("Luas: " + s2.luas());
        System.out.println("Keliling: " + s2.keliling());

        Shape s3 = new Square(5.0, "hijau", true);
        System.out.println(s3);
        System.out.println("Luas: " + s3.luas());
        System.out.println("Keliling: " + s3.keliling());
    }
}
