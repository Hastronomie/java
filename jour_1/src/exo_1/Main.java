package exo_1;
import java.util.Scanner;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Veuillez saisir un nombre :");

        int number = sc.nextInt();
        int tenTicket = 0;
        int fiveTicket = 0;
        int twoTicket = 0;
        int rest = 0;

        if (number !=0 ) {
            if (number >= 5 && number % 2 != 0) {
                fiveTicket = 1;
                number -= 5;
            }

            tenTicket = number / 10;
            number = number % 10;

            twoTicket = number / 2;
            number = number % 2;

            rest = number;

        }
        System.out.println("Cela fait " + tenTicket + " billets de 10, " + fiveTicket + " billets de 5, et " + twoTicket + " pièces de 2. Et il reste: "+ rest);
    }
}
