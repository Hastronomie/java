package exo1;

public class BankAccount {
    protected String name;
    protected int sold;
    protected int check;
    private int interest;

    public BankAccount(String name, int sold) {
        this.name = name;
        this.sold = sold;

    }

    public BankAccount(String name, int sold,  int check) {
        this.name = name;
        this.sold = sold;
        this.check = check;
    }

    public BankAccount(String name, int sold, int check, int interest) {
        this.name = name;
        this.sold = sold;
        this.check = check;
        this.interest = interest;
    }

    public void deposite(float amount) {
        this.sold += amount;
    }

    public void withdraw(float amount) {
        this.sold -= amount;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public float getSold() { return sold; }
    public void setSold(int sold) { this.sold = sold; }
}
