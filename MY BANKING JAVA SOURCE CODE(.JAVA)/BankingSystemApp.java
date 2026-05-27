package bankingsystemapp;

import java.util.ArrayList;

import java.util.Scanner;

import java.util.InputMismatchException;

public class BankingSystemApp {

    static ArrayList<Customer> customers = new ArrayList<>();

    static ArrayList<Account> accounts = new ArrayList<>();

    static ArrayList<Transaction> transactions = new ArrayList<>();

    Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        customers.add(new Customer(1, "BANDILE", "HLATSHWAYO", "bandile2513@gmail.com"));
        customers.add(new Customer(1, "KHAYA", "MNDAWENI", "khaya012@gmail.com"));
        customers.add(new Customer(3, "JUNIOR", "Khabhazela", "khabazela24@gmail.com"));
        customers.add(new Customer(4, "NALEDI", "KHOTLE", "naledi23@gmail.com"));
        customers.add(new Customer(5, "KARABO", "MABOE", "karabo69@gmail.com"));
        accounts.add(new Account(101, 1, "Savings", 8000));
        accounts.add(new Account(102, 2, "Current", 2200));

        BankingSystemApp app = new BankingSystemApp();

        app.run();

    }

    public void run() {

        int choice = -1;

        do {

            System.out.println("\n========== BANDILE'S SMART BANKING ==========");
            System.out.println("1. Customer Management");

            System.out.println("2. Account Management");

            System.out.println("3. Transaction Processing");

            System.out.println("4. View Transactions");

            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        customerMenu();
                        break;
                    case 2:
                        accountMenu();

                        break;
                    case 3:
                        transactionMenu();
                        break;
                    case 4:
                        viewTransactions();
                        break;
                    case 0:
                        System.out.println("System Closed");
                        break;
                    default:
                        System.out.println("Invalid Choice");
                }
            } catch (InputMismatchException e) {

                System.out.println("Numbers Only");

                scanner.nextLine();
            }
        } while (choice != 0);
    }
    // CUSTOMER MENU
    public void customerMenu() {
        int choice;
        do {
            System.out.println("------ CUSTOMER MANAGEMENT ------");
            System.out.println("1. Register Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    registerCustomer();
                    break;
                case 2:
                    viewCustomers();
                    break;
                case 3:
                    updateCustomer();
                    break;
                case 4:
                    deleteCustomer();
                    break;
            }

        } while (choice != 0);

    }

    // ACCOUNT MENU

    public void accountMenu() {

        int choice;

        do {
            System.out.println("------ ACCOUNT MANAGEMENT ------");

            System.out.println("1. Create Account");

            System.out.println("2. View Accounts");

            System.out.println("3. Close Account");

            System.out.println("0. Back");

            System.out.print("Choice: ");

            choice = scanner.nextInt();

            scanner.nextLine();

            switch (choice) {

                case 1:

                    createAccount();

                    break;

                case 2:

                    viewAccounts();

                    break;

                case 3:

                    closeAccount();

                    break;
            }

        } while (choice != 0);

    }

    // TRANSACTION MENU

    public void transactionMenu() {

        int choice;

        do {

            System.out.println("\n------ TRANSACTIONS ------");

            System.out.println("1. Deposit");

            System.out.println("2. Withdraw");

            System.out.println("3. Transfer");

            System.out.println("4. Check Balance");

            System.out.println("0. Back");

            System.out.print("Choice: ");

            choice = scanner.nextInt();

            scanner.nextLine();

            switch (choice) {

                case 1:

                    deposit();

                    break;

                case 2:

                    withdraw();

                    break;

                case 3:

                    transfer();

                    break;

                case 4:

                    checkBalance();

                    break;

            }

        } while (choice != 0);

    }

    // CUSTOMER FUNCTIONS

    public void registerCustomer() {

        System.out.print("Customer ID: ");

        int id = scanner.nextInt();

        scanner.nextLine();

        System.out.print("First Name: ");

        String first = scanner.nextLine();

        System.out.print("Last Name: ");

        String last = scanner.nextLine();

        System.out.print("Email: ");

        String email = scanner.nextLine();

        customers.add(new Customer(id, first, last, email));

        System.out.println("Customer Registered");

    }

    public void viewCustomers() {

        System.out.println("\n--- CUSTOMERS ---");

        for (Customer c : customers) {

            System.out.println(

                    c.customerId + " | "

                    + c.firstName + " | "

                    + c.lastName + " | "

                    + c.email

            );

        }

    }

    public void updateCustomer() {

        System.out.print("Enter Customer ID: ");

        int id = scanner.nextInt();

        scanner.nextLine();

        for (Customer c : customers) {

            if (c.customerId == id) {

                System.out.print("New First Name: ");

                c.firstName = scanner.nextLine();

                System.out.print("New Last Name: ");

                c.lastName = scanner.nextLine();

                System.out.print("New Email: ");

                c.email = scanner.nextLine();

                System.out.println("Customer Updated");

                return;

            }

        }

        System.out.println("Customer Not Found");

    }

    public void deleteCustomer() {

        System.out.print("Enter Customer ID: ");

        int id = scanner.nextInt();

        for (Customer c : customers) {

            if (c.customerId == id) {

                customers.remove(c);

                System.out.println("Customer Deleted");

                return;

            }

        }

        System.out.println("Customer Not Found");

    }

    // ACCOUNT FUNCTIONS

    public void createAccount() {

        System.out.print("Account ID: ");

        int accId = scanner.nextInt();

        System.out.print("Customer ID: ");

        int custId = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Account Type: ");

        String type = scanner.nextLine();

        System.out.print("Initial Deposit: ");

        double balance = scanner.nextDouble();

        accounts.add(new Account(accId, custId, type, balance));

        System.out.println("Account Created");

    }

    public void viewAccounts() {

        System.out.println("\n--- ACCOUNTS ---");

        for (Account a : accounts) {

            System.out.println(

                    a.accountId + " | "

                    + a.accountType + " | "

                    + "Balance: R" + a.balance

            );

        }

    }

    public void closeAccount() {

        System.out.print("Enter Account ID: ");

        int id = scanner.nextInt();

        for (Account a : accounts) {

            if (a.accountId == id) {

                accounts.remove(a);

                System.out.println("Account Closed");

                return;

            }

        }

        System.out.println("Account Not Found");

    }

    // TRANSACTION FUNCTIONS

    public void deposit() {

        System.out.print("Account ID: ");

        int id = scanner.nextInt();

        System.out.print("Amount: ");

        double amount = scanner.nextDouble();

        for (Account a : accounts) {

            if (a.accountId == id) {

                a.balance += amount;

                transactions.add(

                        new Transaction("Deposit", amount)

                );

                System.out.println("Deposit Successful");

                return;

            }

        }

        System.out.println("Account Not Found");

    }

    public void withdraw() {

        System.out.print("Account ID: ");

        int id = scanner.nextInt();

        System.out.print("Amount: ");

        double amount = scanner.nextDouble();

        for (Account a : accounts) {

            if (a.accountId == id) {

                if (a.balance >= amount) {

                    a.balance -= amount;

                    transactions.add(

                            new Transaction("Withdrawal", amount)

                    );

                    System.out.println("Withdrawal Successful");

                } else {

                    System.out.println("Insufficient Funds");

                }

                return;

            }

        }

        System.out.println("Account Not Found");

    }

    public void transfer() {

        System.out.print("From Account: ");

        int from = scanner.nextInt();

        System.out.print("To Account: ");

        int to = scanner.nextInt();

        System.out.print("Amount: ");

        double amount = scanner.nextDouble();

        Account sender = null;

        Account receiver = null;

        for (Account a : accounts) {

            if (a.accountId == from) {

                sender = a;

            }

            if (a.accountId == to) {

                receiver = a;

            }

        }

        if (sender == null || receiver == null) {

            System.out.println("Account Not Found");

            return;

        }

        if (sender.balance < amount) {

            System.out.println("Insufficient Funds");

            return;

        }

        sender.balance -= amount;

        receiver.balance += amount;

        transactions.add(

                new Transaction("Transfer", amount)

        );

        System.out.println("Transfer Successful");

    }

    public void checkBalance() {

        System.out.print("Enter Account ID: ");

        int id = scanner.nextInt();

        for (Account a : accounts) {

            if (a.accountId == id) {

                System.out.println("Balance: R" + a.balance);

                return;

            }

        }

        System.out.println("Account Not Found");

    }

    public void viewTransactions() {

        System.out.println("\n--- TRANSACTIONS ---");

        for (Transaction t : transactions) {

            System.out.println(

                    t.type + " | R" + t.amount

            );

        }

    }

}

// CUSTOMER CLASS

class Customer {

    int customerId;

    String firstName;

    String lastName;

    String email;

    public Customer(int customerId,

            String firstName,

            String lastName,

            String email) {

        this.customerId = customerId;

        this.firstName = firstName;

        this.lastName = lastName;

        this.email = email;

    }

}

// ACCOUNT CLASS

class Account {

    int accountId;

    int customerId;

    String accountType;

    double balance;

    public Account(int accountId,

            int customerId,

            String accountType,

            double balance) {

        this.accountId = accountId;

        this.customerId = customerId;

        this.accountType = accountType;

        this.balance = balance;

    }

}

// TRANSACTION CLASS

class Transaction {

    String type;

    double amount;

    public Transaction(String type, double amount) {

        this.type = type;

        this.amount = amount;

    }

}