import java.util.Date;

public class Student extends Person {
    private String studentId;
    private double gpa;
    private String major;
    private String degree;
    private int graduationYear;

    public Student(String firstName, String middleName, String lastName, Date dateOfBirth,
                   String studentId, String major, String degree, int graduationYear) {
        super(firstName, middleName, lastName, dateOfBirth);
        this.studentId = studentId;
        this.major = major;
        this.degree = degree;
        this.graduationYear = graduationYear;
        this.gpa = 0.0;
    }

    public String getStudentId() { return studentId; }
    public double getGpa() { return gpa; }
    public String getMajor() { return major; }
    public String getDegree() { return degree; }
    public int getGraduationYear() { return graduationYear; }

    public void changeMajor(String newMajor) {
        major = newMajor;
    }

    public double calculateGpa(String[] grades) {
        double total = 0;
        for (String g : grades) {
            switch (g) {
                case "A":  total += 4.0;  break;
                case "A-": total += 3.67; break;
                case "B+": total += 3.33; break;
                case "B":  total += 3.0;  break;
                case "B-": total += 2.67; break;
                case "C+": total += 2.33; break;
                case "C":  total += 2.0;  break;
                case "D":  total += 1.0;  break;
                default:   total += 0.0;  break;
            }
        }
        gpa = grades.length == 0 ? 0.0 : total / grades.length;
        return gpa;
    }
}