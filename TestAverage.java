import java.util.Scanner;

public class TestAverage {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double[] scores = new double[5];
        double sum = 0;
        for (int i = 0; i < scores.length; i++) {
            System.out.print("Masukkan nilai tes ke-" + (i + 1) + " (0-100): ");
            scores[i] = in.nextDouble();
            sum += scores[i];
        }
        System.out.println("Rata-rata = " + sum / scores.length);
    }
}