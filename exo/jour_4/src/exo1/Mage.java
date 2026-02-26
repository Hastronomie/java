package exo1;

public class Mage extends Character{
    public Mage(String name, int hp, int attack, int defence, int money) {
        super(name, hp, attack, defence, money);
    }

    public void passive() {
        this.hp++;
    }

}
