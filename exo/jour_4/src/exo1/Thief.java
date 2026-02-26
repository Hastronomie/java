package exo1;

public class Thief extends Character{
    public Thief(String name, int hp, int attack, int defence, int money) {
        super(name, hp, attack, defence, money);
    }

    public void passive() {
        this.money += 5;
    }

}
