package exo2;

public class Main {
    public static void main(String[] args) {
        Decks hand = new Decks();

        hand.generateHand();
        hand.displayHand();
        System.out.println("\nYour hand is: ");
        hand.identifyHand();
    }
}