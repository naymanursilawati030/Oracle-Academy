public class Hand {
    Card[] cards = new Card[5];
    int count = 0;

    public void add(Card c) {
        if (count < 5) cards[count++] = c;
    }

    public int getPoints() {
        int total = 0, aces = 0;
        for (int i = 0; i < count; i++) {
            total += cards[i].points;
            if (cards[i].name.equals("Ace")) aces++;
        }
        while (total > 21 && aces > 0) {   // Ace turun dari 11 menjadi 1
            total -= 10;
            aces--;
        }
        return total;
    }

    public void print() {
        for (int i = 0; i < count; i++) System.out.println("  " + cards[i]);
        System.out.println("  Total poin: " + getPoints());
    }
}