import java.util.Scanner;

public class Planet {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Berat Anda di Bumi (lbs): ");
        double weight = in.nextDouble();
        System.out.println("Pilih planet:");
        System.out.println("1. Merkurius");
        System.out.println("2. Venus");
        System.out.println("3. Mars");
        System.out.println("4. Jupiter");
        System.out.println("5. Saturnus");
        System.out.println("6. Uranus");
        System.out.println("7. Neptunus");
        System.out.print("Pilihan (1-7): ");
        int choice = in.nextInt();
        String name;
        double factor;
        switch (choice) {
            case 1: name = "Mercury"; factor = 0.38; break;
            case 2: name = "Venus";   factor = 0.91; break;
            case 3: name = "Mars";    factor = 0.38; break;
            case 4: name = "Jupiter"; factor = 2.36; break;
            case 5: name = "Saturn";  factor = 0.92; break;
            case 6: name = "Uranus";  factor = 0.89; break;
            case 7: name = "Neptune"; factor = 1.13; break;
            default:
                System.out.println("Pilihan tidak valid.");
                return;
        }
        System.out.println("Your weight on " + name + " is " + weight * factor + " lbs.");
    }
}