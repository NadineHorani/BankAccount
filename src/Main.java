public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(100);
        try {
            account.deposit(-200); // man kan ikke lægge minus værdi i balancen
        } catch (IllegalArgumentException e){
            System.out.println("Fejl: " + e.getMessage());
        }

        try {
            account.withdraw(200); // man kan ikke hæve mere end hvad man har (100)
        } catch (IllegalArgumentException e) {
            System.out.println("Fejl: " + e.getMessage());
        }
    }
}


