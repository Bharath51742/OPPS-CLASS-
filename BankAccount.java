
class BankAccount {

    String AccountHolderName;
    int AccountNumber;
    int balance;

    
    BankAccount(String name, int number, int amount) {
        AccountHolderName = name;
        AccountNumber = number;
        balance = amount;
    }

    
    void deposit(int amount) {
        balance = balance + amount;
    }

    
    void withdraw(int amount) {
        balance = balance - amount;
    }

    
    void display() {
        System.out.println("Account Holder Name = " + AccountHolderName);
        System.out.println("Account Number = " + AccountNumber);
        System.out.println("Balance = " + balance);
    }

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount("Alice", 1022345, 200000);

        b1.deposit(5000);
        b1.withdraw(10000);

        b1.display();
    }
}
