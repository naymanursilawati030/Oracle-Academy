public class BooleanTest {

    public static void main(String[] args) {
        int i = 5;
        int j = 6;
        boolean trueFalse;

        trueFalse = (j < 5);
        System.out.println("1.  " + trueFalse);
        trueFalse = (j > 3);
        System.out.println("2.  " + trueFalse);
        trueFalse = (j < i);
        System.out.println("3.  " + trueFalse);
        trueFalse = (i < 5);
        System.out.println("4.  " + trueFalse);
        trueFalse = (j <= 5);
        System.out.println("5.  " + trueFalse);
        trueFalse = (6 < 6);
        System.out.println("6.  " + trueFalse);
        trueFalse = (i != j);
        System.out.println("7.  " + trueFalse);
        trueFalse = (i == j || i < 50);
        System.out.println("8.  " + trueFalse);
        trueFalse = (i == j && i < 50);
        System.out.println("9.  " + trueFalse);
        trueFalse = (i > j || trueFalse && j >= 4);
        System.out.println("10. " + trueFalse);
        trueFalse = (!(i < 2 && j == 5));
        System.out.println("11. " + trueFalse);
        trueFalse = !trueFalse;
        System.out.println("12. " + trueFalse);
    }
}