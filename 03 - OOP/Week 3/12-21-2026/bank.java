class Bank {
    private int balance;

    public Bank(int balance) {
        this.balance = balance;
    }

    public void deposit(int amount) {
        balance += amount;
    }

    public void withdraw(int amount) {
        if (amount <= balance)
            balance -= amount;
        else
            System.out.printf("Insufficient balance\n");
    }

    public void display() {
        System.out.printf("Balance: %d\n", balance);
    }
}

class BankDemo {
    public static void main(String[] args) {
        Bank b = new Bank(1000);

        b.deposit(500);
        b.withdraw(200);
        b.display();
    }
}
