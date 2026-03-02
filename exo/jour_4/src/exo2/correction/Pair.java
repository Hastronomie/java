package exo2.correction;

import java.util.ArrayList;

import exo2.correction.Card;

public class Pair implements IRule {
    public Pair() {

    }

    public void displayName() {
        System.out.println(" Pair");
    }

    public boolean checkRule(ArrayList<Card> cards) {
        Card card = cards.get(0);
        int count = 0;
        for(int i = 0; i < cards.size(); i ++ ) {
            card = cards.get(i);
            count = 0;

            for( int j = 0 ; j < cards.size(); j ++ ) {
                if ( card.getValue() == cards.get(j).getValue()) {
                    count ++;
                }
            }

            if ( count == 2 )
                return true;
        }


        return false;
    }
}