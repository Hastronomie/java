package exo2.correction;

import java.util.ArrayList;

import exo2.correction.Card;

public interface IRule {
    boolean checkRule(ArrayList<Card> cards);
    void displayName();
}