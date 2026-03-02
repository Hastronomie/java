package exo2.correction;

import java.util.ArrayList;

import exo2.correction.DoublePair;
import exo2.correction.FlushRule;
import exo2.correction.IRule;
import exo2.correction.Pair;

public class PokerHand {
    private ArrayList<Card> cards;
    private IRule rule;
    //private DoublePair rule2;
    private ArrayList<IRule> rules;

    public PokerHand() {
        this.cards = new ArrayList<Card>();
        this.rules = new ArrayList<IRule>();

        this.rules.add(new FlushRule());
        this.rules.add(new DoublePair());
        this.rules.add(new Pair());
    }

    public void addCard( Card c ) {
        this.cards.add(c);
    }

    public void showHand() {
        boolean hasHand = false;
        for(int i = 0 ; i < this.rules.size(); i++ ) {
            if ( this.rules.get(i).checkRule(this.cards)) {
                this.rules.get(i).displayName();
                hasHand = true;
                break;
            }
        }

        if ( hasHand == false ) {
            System.out.println("Pas de main");
        }

    }

    public String toString() {
        String s = "";
        for(int i = 0; i < this.cards.size(); i ++ ) {
            s += this.cards.get(i).toString() + "\n";
        }
        return s;
    }
}