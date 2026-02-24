package exo_3;

public class Main {
    public static void main(String[] args) {
        Time time = new Time (20,50,30);
        System.out.println(time);

        time.addSeconds(500);
        System.out.println(time);
    }
}
