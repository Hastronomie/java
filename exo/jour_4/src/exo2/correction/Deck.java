package exo2.correction;


import java.util.ArrayList;
import java.util.Collections;

public class Deck {
    private ArrayList<Card> cards;

    public Deck() {
        this.cards = new ArrayList<Card>();
        this.generateCards();
    }

    private void generateCards() {

        String[] colors = { "PIQUE", "COEUR", "CARREAU", "TREFLE" };

        for( int i = 0 ; i < 4 ; i ++ ) {
            for( int j = 2; j <= 14 ; j++ ){

                Card c = new Card(colors[i] , j);
                cards.add(c);
            }
        }

        /*
        for(int i = 0; i < 52 ; i++ ) {
            Card c = new Card(colors[i % 4], i % 14 + 2);
            cards.add(c);
        }*/
    }

    public PokerHand drawHand() {
        PokerHand hand = new PokerHand();
        Collections.shuffle(this.cards);

        for(int i = 0; i < 5; i++ ) {
            hand.addCard(this.cards.get(0));
            this.cards.remove(0);
        }

        return hand;
    }

    public String toString() {
        String s = "";
        for(int i = 0; i < this.cards.size(); i ++ ) {
            s += this.cards.get(i).toString() + "\n";
        }
        return s;
    }
}