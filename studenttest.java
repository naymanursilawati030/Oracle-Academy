public class StudentTest {
    public static void main(String[] args) {
        Student s1 = new Student("Mary Jones", 14, 46);
        Student s2 = new Student("John Stiner", 60, 173);
        Student s3 = new Student("Ari Samala", 31, 69);
        Student[] all = {s1, s2, s3};
        for (Student s : all)
            System.out.println(s.getName() + ": " + s.getCredits() + " kredit, "
                + s.getGradePoints() + " poin mutu, IP = " + s.getGpa());
        s3.addCredits(13, 52);
        System.out.println("Setelah tambah: " + s3.getName() + ": " + s3.getCredits()
            + " kredit, " + s3.getGradePoints() + " poin mutu, IP = " + s3.getGpa());
    }
}