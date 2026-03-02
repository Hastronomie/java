package exo2.correction;

import java.util.ArrayList;

import exo2.correction.Card;

public class FlushRule implements IRule {
    public FlushRule() {

    }

    public void displayName() {
        System.out.println("Couleur");
    }

    public boolean checkRule(ArrayList<Card> cards) {
        // couleur
        Card c = cards.get(0);
        String color = c.getColor();
        int count = 0;
        for(int i = 0; i < cards.size(); i++ ) {
            if ( cards.get(i).getColor() != color ) {
                return false;
            } else {
                count ++;
            }
        }

        if ( count == 5)
            return true;

        return false;
    }
}