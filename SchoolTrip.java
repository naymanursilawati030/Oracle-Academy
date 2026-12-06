import java.util.Scanner;

public class SchoolTrip {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Jumlah orang yang mendaftar: ");
        int people = in.nextInt();
        int buses = people / 45;
        int inVan = people % 45;
        System.out.println("Jumlah bus: " + buses);
        System.out.println("Jumlah orang yang naik van: " + inVan);
    }
}