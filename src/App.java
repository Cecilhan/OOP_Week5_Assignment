import java.util.Scanner;

public class App{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        int choice = 0;

        while (choice != 3) {

            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Quit");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                int adminChoice = 0;

                while (adminChoice != 6) {

                    System.out.println("1. Add Customer");
                    System.out.println("2. Search Customer");
                    System.out.println("3. Delete Customer");
                    System.out.println("4. Display Customers");
                    System.out.println("5. Create Account");
                    System.out.println("6. Back");

                    adminChoice = sc.nextInt();
                    sc.nextLine();

                    if (adminChoice == 1) {
                        System.out.print("First Name: ");
                        String f = sc.nextLine();
                        System.out.print("Last Name: ");
                        String l = sc.nextLine();
                        System.out.print("ID: ");
                        String id = sc.nextLine();

                        bank.addCustomer(new Customer(f, l, id));
                    }

                    else if (adminChoice == 2) {
                        System.out.print("First Name: ");
                        Customer c = bank.searchCustomer(sc.nextLine());
                        if (c != null)
                            c.display();
                        else
                            System.out.println("Not found");
                    }

                    else if (adminChoice == 3) {
                        System.out.print("First Name: ");
                        bank.deleteCustomer(sc.nextLine());
                    }

                    else if (adminChoice == 4) {
                        bank.displayCustomers();
                    }

                    else if (adminChoice == 5) {
                        System.out.print("Customer First Name: ");
                        Customer c = bank.searchCustomer(sc.nextLine());
                        if (c != null) {
                            System.out.print("Account Number: ");
                            String accNo = sc.nextLine();
                            c.addAccount(new Account(accNo));
                        }
                    }
                }
            }

            else if (choice == 2) {

                System.out.print("First Name: ");
                Customer c = bank.searchCustomer(sc.nextLine());

                if (c == null) {
                    System.out.println("Not found");
                    continue;
                }

                if (c.getAccounts().isEmpty()) {
                    System.out.println("No account");
                    continue;
                }

                Account acc = c.getAccounts().get(0);

                int custChoice = 0;

                while (custChoice != 5) {

                    System.out.println("1. Balance");
                    System.out.println("2. Deposit");
                    System.out.println("3. Withdraw");
                    System.out.println("4. Transfer");
                    System.out.println("5. Back");

                    custChoice = sc.nextInt();

                    if (custChoice == 1) {
                        System.out.println(acc.getBalance());
                    }

                    else if (custChoice == 2) {
                        System.out.print("Amount: ");
                        acc.deposit(sc.nextDouble());
                    }

                    else if (custChoice == 3) {
                        System.out.print("Amount: ");
                        acc.withdraw(sc.nextDouble());
                    }

                    else if (custChoice == 4) {
                        System.out.print("Receiver First Name: ");
                        sc.nextLine();
                        Customer r = bank.searchCustomer(sc.nextLine());
                        if (r != null && !r.getAccounts().isEmpty()) {
                            System.out.print("Amount: ");
                            double amt = sc.nextDouble();
                            acc.transfer(r.getAccounts().get(0), amt);
                        }
                    }
                }
            }
        }

        System.out.println("End");
    }
}