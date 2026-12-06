import java.util.Scanner;

public class Paint {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Tinggi (kaki): "); double h = in.nextDouble();
        System.out.print("Panjang (kaki): "); double l = in.nextDouble();
        System.out.print("Lebar (kaki): "); double w = in.nextDouble();
        double area = 2 * (l + w) * h + l * w;
        int big = (int) (area / 1500);
        double rest = area - big * 1500;
        int small = (int) Math.ceil(rest / 300);
        if (small * 4 > 15) { big++; small = 0; }
        System.out.println("Luas: " + area + " kaki persegi");
        System.out.println("Ember 5 liter: " + big + ", ember 1 liter: " + small
                + ", biaya: $" + (big * 15 + small * 4));
    }
}