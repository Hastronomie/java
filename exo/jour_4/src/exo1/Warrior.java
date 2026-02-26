package exo1;


public class Warrior extends Character{
    public Warrior(String name, int hp, int attack, int defence, int money) {
        super(name, hp, attack, defence, money);
    }

    public void passive() {
        this.attack ++;
        this.hp --;
    }

}
