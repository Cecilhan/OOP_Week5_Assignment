import java.util.ArrayList;

public class Bank {
    private ArrayList<Customer> customers;

    public Bank() {
        customers = new ArrayList<>();
    }

    public void addCustomer(Customer c) {
        customers.add(c);
    }

    public Customer searchCustomer(String firstName) {
        for (Customer c : customers) {
            if (c.getFirstName().equalsIgnoreCase(firstName)) {
                return c;
            }
        }
        return null;
    }

    public void deleteCustomer(String firstName) {
        Customer c = searchCustomer(firstName);
        if (c != null) {
            customers.remove(c);
        }
    }

    public void displayCustomers() {
        for (Customer c : customers) {
            System.out.println(c.getFirstName() + " - " + c.getId());
        }
    }
}