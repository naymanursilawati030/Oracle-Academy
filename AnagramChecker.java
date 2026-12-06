import java.util.*;

public class Anagram {
    static String clean(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toLowerCase().toCharArray())
            if (Character.isLetter(c)) sb.append(c);
        char[] a = sb.toString().toCharArray();
        Arrays.sort(a);
        return new String(a);
    }

    public static void main(String[] x) {
        Scanner in = new Scanner(System.in);
        System.out.print("String pertama: ");
        String s1 = in.nextLine();
        System.out.print("String kedua: ");
        String s2 = in.nextLine();
        System.out.println(clean(s1).equals(clean(s2)) ? "Anagram" : "Bukan anagram");
    }
}