import java.util.Scanner;

public class CalcSwitch {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan bilangan pertama: ");
        double a = in.nextDouble();
        System.out.print("Masukkan bilangan kedua: ");
        double b = in.nextDouble();
        System.out.print("Masukkan operator (*, +, /, %, -): ");
        char op = in.next().charAt(0);
        double result;
        switch (op) {
            case '*': result = a * b; break;
            case '+': result = a + b; break;
            case '/': result = a / b; break;
            case '%': result = a % b; break;
            case '-': result = a - b; break;
            default:
                System.out.println("Operator tidak dikenal.");
                return;
        }
        System.out.println(a + " " + op + " " + b + " = " + result);
    }
}