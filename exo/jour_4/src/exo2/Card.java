package exo2;
import java.util.Random;

public class Card implements Comparable<Card> {
    private String color;
    private int value;

    public Card(String color, int value) {
        this.color = color;
        this.value = value;
    }

    @Override
    public int compareTo(Card c) {
        if (this.value > c.value)
            return 1;
        if (this. value < c.value)
            return -1;
        return this.color.compareTo(c.color);
    }

    @Override
    public String toString() {

        String faceValue = String.valueOf(value);

        if (value == 11) faceValue = "Jack";
        if (value == 12) faceValue = "Queen";
        if (value == 13) faceValue = "King";
        if (value == 14) faceValue = "Ace";
        return faceValue + " of " + color;
    }

    public static Card generateRandomCard() {
        Random rand = new Random();
        String[] colors = {"Spade", "Heart", "Diamond", "Club"};
        int randomNumber = rand.nextInt(13) + 2;
        String randomColor = colors[rand.nextInt(colors.length)];

        return new Card(randomColor, randomNumber);
    }

    public boolean equals(Card c) {
        return this.color.equals(c.color) && this.value == c.value;
    }

    public int getValue() {
        return this.value;
    }

    public String getColor() {
        return this.color;
    }
}