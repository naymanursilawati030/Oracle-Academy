import java.util.Scanner;

public class Main {
    static Card randomCard() {
        int suitNumber = (int) (Math.random() * 4.0 + 1);
        int faceNumber = (int) (Math.random() * 13.0 + 1);
        return new Card(suitNumber, faceNumber);
    }

    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        Card[] hand = new Card[5];
        int count = 0, total = 0;

        hand[count] = randomCard(); System.out.println(hand[count]); total += hand[count].points; count++;
        hand[count] = randomCard(); System.out.println(hand[count]); total += hand[count].points; count++;

        System.out.println("Total poin: " + total);

        while (total <= 21 && count < 5) {
            System.out.print("Ingin kartu lagi? (y/n): ");
            if (!in.next().equalsIgnoreCase("y")) break;
            hand[count] = randomCard();
            total += hand[count].points;
            count++;
            System.out.println("Hand Anda:");
            for (int i = 0; i < count; i++) System.out.println("  " + hand[i]);
            System.out.println("Total poin: " + total);
        }
        if (total > 21) System.out.println("Poin melebihi 21!");
    }
}