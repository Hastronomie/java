package exo2.correction;

public class Card implements Comparable<Card> {
    private String color;
    private int value;

    public Card(String color, int value) {
        this.color = color;
        this.value = value;
    }

    public String getColor() {
        return this.color;
    }

    public String toString() {
        String value;
        switch(this.value) {
            case 14:
                value = "As";
                break;
            case 11:
                value = "Valet";
                break;
            case 12:
                value = "Dame";
                break;
            case 13:
                value = "Roi";
                break;
            default:
                value = ""+ this.value;
                break;
        }
        return value + " de " + this.color;
    }

    public int compareTo(Card c ) {
        if ( this.value < c.value )
            return -1;

        if ( this.value > c.value )
            return 1;

        return 0;
    }

    public static Card generateCard() {
        String[] colors = { "Pique", "Coeur" , "Carreau", "Trefle"};
        int value = (int)(Math.random() * 13 + 1);
        int color = (int)(Math.random() * 4 );
        Card c = new Card(colors[color], value);

        return c;
    }
}