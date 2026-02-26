package exo1;

//public class DebitAccount extends BankAccount{
//    private int check;
//    public DebitAccount(String name, int sold){
//        super(name, sold);
//        check = 0;
//    }
//
//    public void withdraw(int amount) {
//        if ((this.sold - amount) >=  check) {
//             super.withdraw(amount);
//        } else {
//            System.out.println("Insufficient funds");
//        }
//    }
//}

public class DebitAccount extends CheckingAccount{ //* C'est moi j'ai roublardé il a dit que c'était malin hihi

    public DebitAccount(String name, int sold) {
        super(name, sold, 0);
    }
}
