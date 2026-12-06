import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan alas: ");
        double b = in.nextDouble();
        System.out.print("Masukkan tinggi: ");
        double h = in.nextDouble();
        double area = 0.5 * b * h;
        System.out.println("Luas segitiga = " + area);
    }
}