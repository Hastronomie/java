package exo1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Main {
    public static class ComparableExample {
        public static void main(String[] args) {
            List<Card> Cards = new ArrayList<>();
            for (int i=0; i < 10; i++) {
            Cards.add(Card.generateRandomCard());
            }

            Collections.sort(Cards);

            for (Card s : Cards) {
                System.out.println(s);
            }
        }


    }
}
