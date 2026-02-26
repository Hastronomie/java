package exo1;

public class CheckingAccount extends BankAccount {
    public CheckingAccount (String name, int sold, int check) {
        super(name, sold, check);

    }
        public void withdraw(int amount) {
        if ((this.sold - amount) >=  this.check) {
            super.withdraw(amount);
        }
        else {
            System.out.println("Insufficient funds");
        }
    }
}

