package exo1;

public abstract class Character {
    protected String name;
    protected int hp;
    protected int attack;
    protected int defence;
    protected int money;

    public Character(String name, int hp, int attack, int defence, int money) {
        this.name = name;
        this.hp = hp;
        this.attack = attack;
        this.defence = defence;
        this.money = money;
    }

    public void passive() {}

    public static void battle (Character warrior, Character ennemy) {
        warrior.hp -= ennemy.attack - warrior.defence;
        ennemy.hp -= warrior.attack - ennemy.defence;

        warrior.passive();

        System.out.println  (warrior.name + ": You: " + warrior.hp + "HP. You take: " +
                            (ennemy.attack-warrior.defence)+ " damages.");

        System.out.println  (ennemy.name + ": Ennemy :" +ennemy.hp + "HP. He takes: " +
                            (warrior.attack-ennemy.defence)+ " damages.");

        if ( warrior.hp <= 0 && ennemy.hp <= 0) System.out.println("Everyone lose ! :(");
        else if (warrior.hp <= 0) System.out.println("You lose !");
        else if (ennemy.hp <= 0) System.out.println("You win !");
    }
}
