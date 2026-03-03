import java.util.ArrayList;

public class Customer {
    private String firstName;
    private String lastName;
    private String id;
    private ArrayList<Account> accounts;

    public Customer(String firstName, String lastName, String id) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
        accounts = new ArrayList<>();
    }

    public String getFirstName() {
        return firstName;
    }

    public String getId() {
        return id;
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    public void display() {
        System.out.println(firstName + " " + lastName);
        System.out.println("ID: " + id);

        for (Account a : accounts) {
            System.out.println("Account: " + a.getAccountNumber());
        }
    }
}