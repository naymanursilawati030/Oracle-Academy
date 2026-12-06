import java.util.Scanner;

public class MountvilleAdmission {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Apakah Anda valedictorian atau salutatorian? (true/false): ");
        boolean topOfClass = input.nextBoolean();

        System.out.print("Jumlah siswa di sekolah Anda: ");
        int schoolSize = input.nextInt();

        System.out.print("GPA Anda: ");
        double gpa = input.nextDouble();

        System.out.print("Skor SAT Anda: ");
        int sat = input.nextInt();

        boolean accepted = (topOfClass && schoolSize >= 1400)
                || (gpa >= 4.0 && sat >= 1100)
                || (gpa >= 3.5 && sat >= 1300)
                || (gpa >= 3.0 && sat >= 1500);

        if (accepted) {
            System.out.println("Selamat! Anda diterima di Mountville University.");
        } else {
            System.out.println("Maaf, Anda belum memenuhi syarat penerimaan.");
        }

        input.close();
    }
}