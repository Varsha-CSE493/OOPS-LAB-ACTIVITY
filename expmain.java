

/*NAME:M.VARSHA*/
/*REGISTER NO:2117250020493*/





import java.util.Scanner;

interface Bank {
    void deposit(double amount);
    void withdraw(double amount);
    void displayBalance();
}

class BankAccount implements Bank {
    double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
        } else {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
        }
    }

    public void displayBalance() {
        System.out.println("Final Balance = " + balance);
    }
}

public class expmain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Initial Balance = ");
        double initialBalance = sc.nextDouble();

        System.out.print("Menu Choice = ");
        int choice = sc.nextInt();

        BankAccount account = new BankAccount(initialBalance);

        if (choice < 1 || choice > 3) {
            System.out.println("Invalid choice");
        }

        sc.close();



       System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
       System.out.println("Name:J.VIJAY "); 
       System.out.println("Reg.no:2117250020511"); 

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        
    }
}
