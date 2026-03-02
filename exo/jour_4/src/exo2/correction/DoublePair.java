package exo2.correction;

import java.util.ArrayList;

import exo2.correction.Card;

public class DoublePair implements IRule {
    public DoublePair() {

    }

    public void displayName() {
        System.out.println("Double Pair");
    }

    public boolean checkRule(ArrayList<Card> cards) {
        Card card = cards.get(0);
        int count = 0;
        int firstPair = 0;
        for(int i = 0; i < cards.size(); i ++ ) {
            card = cards.get(i);
            count = 0;

            for( int j = 0 ; j < cards.size(); j ++ ) {
                if ( card.getValue() == cards.get(j).getValue()) {
                    count ++;
                    firstPair = card.getValue();
                }
            }

            if ( count == 2 )
                break;
        }

        if ( count != 2)
            return false;

        for(int i = 0; i < cards.size(); i ++ ) {
            card = cards.get(i);
            count = 0;

            for( int j = 0 ; j < cards.size(); j ++ ) {
                if ( card.getValue() == cards.get(j).getValue()
                        && cards.get(j).getValue() != firstPair) {
                    count ++;
                    firstPair = card.getValue();
                }
            }

            if ( count == 2 )
                return true;

        }

        return false;
    }
}