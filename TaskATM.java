import java.util.Scanner;

public class TaskATM {
    static boolean authenticated (Scanner scanner){
        int correct=1234;
        int temp=0;
        while (temp<3){
            System.out.print("Enter your 4-digit PIN: ");
            if (scanner.hasNextInt()){
                int entered=scanner.nextInt();
                if (entered==correct){
                    System.out.println("You have successfully logged in");
                    return true;
                }else {
                    temp++;
                    System.out.println("Incorrect PIN");
                }
            }else {
                temp++;
                System.out.println("Invalid input");
                scanner.next();
            }
        }
        System.out.println("Your account has been locked");
        return false;
    }

    static void display(){
        System.out.println("========= ATM =========");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Show Account Status");
        System.out.println("5. Exit");
        System.out.println("=======================");
    }

    static void checkBalance(double balance){
        System.out.println("Current balance: " + balance);
    }

    static double deposit(Scanner scanner, double balance){
        System.out.print("Enter deposit amount: ");
        if (scanner.hasNextDouble()){
            double amount=scanner.nextDouble();
            if (amount<=0){
                System.out.println("Invalid amount");
                return balance;
            }else {
                balance+=amount;
                System.out.println("Updated balance: " + balance);
                return balance;
            }
        }else {
            System.out.println("Invalid input");
            scanner.next();
            return balance;
        }
    }

    static double withdraw(Scanner scanner, double balance){
        System.out.print("Enter withdrawal amount: ");
        if (scanner.hasNextDouble()){
            double amount=scanner.nextDouble();
            if (amount == 0) {
            System.out.println("Transaction cancelled");
            return balance;

        }else if (amount<0){
                System.out.println("Invalid amount");
                return balance;
            }else if (amount>balance){
                System.out.println("Insufficient balance");
                return balance;
            }else {
                balance-=amount;
                System.out.println("Updated balance: " + balance);
                if (balance == 0) {
                System.out.println("Warning Your account is empty");
                }

                return balance;
            }
        }else {
            System.out.println("Invalid input");
            scanner.next();
            return balance;
        }
    }

    static void showAccountStatus(double balance){
        if (balance >= 5000) {
            System.out.println("Account Status: VIP Customer");
        } else if (balance >= 1000) {
            System.out.println("Account Status: Regular Customer");
        } else {
            System.out.println("Account Status: Low Balance");
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double balance=2500.75;
        int transactionCount = 0;
        if (!authenticated(scanner)) {
        return;
        }
        
        int menuChoice=0;
        do {
            display();
            System.out.print("Choose an option: ");
            if (scanner.hasNextInt()){
                menuChoice=scanner.nextInt();
                switch (menuChoice){
                    case 1 -> checkBalance(balance);

                    case 2 -> {
                                double oldBalance = balance;
                                balance = deposit(scanner, balance);
                                if (balance > oldBalance) {
                                    transactionCount++;
                                }
                            }
                    case 3 -> {double oldBalance = balance;
                                balance = withdraw(scanner, balance);

                                if (balance < oldBalance) {
                                    transactionCount++;
                                }
                            }

                    case 4 -> showAccountStatus(balance);

                    case 5 -> { System.out.println("Thank you for using our ATM");
                                System.out.println("Total successful transactions: " + transactionCount);
                            }
                    default -> System.out.println("Invalid option");
                }
            } else {
                System.out.println("Invalid input");
                scanner.next();
            }
            if (menuChoice == 5) {
            break;
            }
        } while (true);
    }
}
