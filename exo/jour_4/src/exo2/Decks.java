package exo2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Decks {
    private List<Card> cards;

    public Decks() {
        this.cards = new ArrayList<>();
    }

    public void generateHand() {
        while (this.cards.size() < 5) {
            Card newCard = Card.generateRandomCard();
            boolean isDuplicate = false;

            for (Card existingCard : this.cards) {
                if (existingCard.compareTo(newCard) == 0) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                this.cards.add(newCard);
            }
        }

        Collections.sort(this.cards);
    }

    public void identifyHand() {
        int pairs = 0;
        int brelan = 0;
        int threeOfAKind = 0;
        int fourOfAKind = 0;
        int matchCount = 1; //? forcément il y a au moins 1 chiffre

    //? Calcul du nombre de chiffres identiques
        for (int i = 1; i < 5; i++) {
            if (this.cards.get(i).getValue() == this.cards.get(i - 1).getValue()) {
                matchCount++;
            } else {
                if (matchCount == 4) {
                    fourOfAKind++;
                }
                if (matchCount == 3) {
                    threeOfAKind++;
                }
                if (matchCount == 2) {
                    pairs++;
                }
                matchCount = 1;
            }
        }
            if (matchCount == 2) pairs++;
            if (matchCount == 3) threeOfAKind++;
            if (matchCount == 4) fourOfAKind++;

            matchCount = 1;

//            //? Ici on évalue si c'est une suite
//        for (int i = 1; i < 5; i++) {
//            if (this.cards.get(i).getValue() == this.cards.get(i - 1).getValue() + 1) {
//                matchCount++;
//            } else {
//                    if (matchCount == 4) {
//                        fourOfAKind++;
//                    }
//                    if (matchCount == 3) {
//                        threeOfAKind++;
//                    }
//            matchCount = 1;
//            }
//        }

            if (matchCount == 3) threeOfAKind++;
            if (matchCount == 4) fourOfAKind++;

        boolean isFlush = true;
        String referenceColor = this.cards.get(0).getColor();
        for (int i = 1; i < 5; i++) {
            if (!this.cards.get(i).getColor().equals(referenceColor)) {
                isFlush = false;
                break;
            }
        }

        //? Ici on évalue c'est si elles se suivent
        boolean isStraight = true;
        for (int i = 1; i < 5; i++) {
            if (this.cards.get(i).getValue() != this.cards.get(i - 1).getValue() + 1) {
                isStraight = false;
                break;
            }
        }
            //? on fais le cas de as, 2, 3, 4, 5
        if (!isStraight && this.cards.get(4).getValue() == 14
                        && this.cards.get(0).getValue() == 2
                        && this.cards.get(1).getValue() == 3
                        && this.cards.get(2).getValue() == 4
                        && this.cards.get(3).getValue() == 5) {
            isStraight = true;
        }
        //? on fais le cas de 10, 11, 12, 13, 14
        boolean isRoyal = isStraight
                            && this.cards.get(4).getValue() == 14
                            && this.cards.get(0).getValue() == 10
                            && this.cards.get(1).getValue() == 11
                            && this.cards.get(2).getValue() == 12
                            && this.cards.get(3).getValue() == 13;

        //? Print dans la console de la déduction
        if (isFlush && isRoyal) {
            System.out.println("Royal Flush");
        }
        if (isFlush && isStraight) {
            System.out.println("Straight Flush");
        }
        if (fourOfAKind == 1) {
            System.out.println("Four of a Kind");
        }
        if (threeOfAKind == 1 && pairs == 1) {
            System.out.println("Full House");
        }
        if (isFlush) {
            System.out.println("Flush");
        }
        if (isStraight) {
            System.out.println("Straight");
        }
        if (threeOfAKind == 1) {
            System.out.println("Three of a Kind");
        }
        if (pairs == 2) {
            System.out.println("Two Pair ");
        }
        if (pairs == 1) {
            System.out.println("One Pair");
        } else {
            System.out.println("High Card");
        }
    }

    public void displayHand() {
        for (Card s : this.cards) {
            System.out.println(s.toString());
        }
    }

    public List<Card> getCards() {
        return this.cards;
    }
}