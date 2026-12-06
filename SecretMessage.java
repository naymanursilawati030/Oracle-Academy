import java.util.Scanner;

public class Secret {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String code = "DWELHOR";
        String msg = "";
        int count = 0;
        while (count < 10) {
            System.out.print("Masukkan angka ke-" + (count + 1) + ": ");
            int n = in.nextInt();
            if (n >= 1 && n <= 7) { msg += code.charAt(n - 1); count++; }
            else System.out.println("Angka belum terpecahkan, masukkan angka baru.");
        }
        System.out.println("Pesan: " + msg);
    }
}