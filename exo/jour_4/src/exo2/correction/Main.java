package exo2.correction;

public class Main {
    public static void main(String[] args) {
        Deck d = new Deck();
        System.out.println(d);
        PokerHand hand = d.drawHand();
        System.out.println(hand);
        hand.showHand();
    }
}
