package gr.aueb.cf.ch12;

public class Account {
    private long id;
    private String iban;
    private String firstname;
    private String lastname;
    private String taxNumber;
    private double balance;

    public Account() {

    }

    public Account(long id, String iban, String firstname, String lastname,
                   String taxNumber, double balance) {
        this.id = id;
        this.iban = iban;
        this.firstname = firstname;
        this.lastname = lastname;
        this.taxNumber = taxNumber;
        this.balance = balance;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }


    public String getTaxNumber() {
        return taxNumber;
    }

    public void setTaxNumber(String taxNumber) {
        this.taxNumber = taxNumber;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Public API - Content

    /**
     * Deposits a positive amount to the account balance
     * if the amount is negative, an exception is thrown.
     * @param amount
     * @throws Exception
     */
    public void deposit(double amount) throws Exception {
        try {
            if (amount < 0) {
                throw new Exception("The amount must be positive");
            }
            balance += amount;
            // audit trail: who, when, what balance
        } catch (Exception e) {
            System.err.printf("Negative amount=%f is not allowed. %s", amount, e.getCause());
            throw e;
        }
    }

    public void withdraw(double amount, String taxNumber) throws Exception {
        try {
            if (amount <= 0) {
                throw  new Exception("The amount must be mismatch");
            }
            if (!isTaxNumberValid(taxNumber)) {
                throw new Exception("Tax number mismatch");
            }
            if (balance < amount) {
                throw new Exception("Insufficient balance");
            }
            balance -= amount;

        } catch (Exception e) {
            System.err.printf("Withdrawal of amount=%f failed. %s", amount, e.getMessage());
            throw e;
        }
    }

    public double getAccountBalance() {
        return balance;
    }

    private boolean isTaxNumberValid(String taxNumber) {
 //       return this.taxNumber.equals(taxNumber);        // not null safe
 //       return Objects.equals(this.taxNumber, taxNumber);   // null safe

        return this.taxNumber != null && this.taxNumber.equals(taxNumber);
    }
}
