package ua.model;


public class Account {

    private final long id;
    private final String accountNumber;
    private final Customer owner;
    private final Branch branch;
    private final AccountType type;
    private double balance;

    public Account(long id,
                   String accountNumber,
                   Customer owner,
                   Branch branch,
                   AccountType type,
                   double balance) {
        if (id <= 0) throw new IllegalArgumentException("id must be > 0");
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("accountNumber must not be blank");
        }
        if (owner == null) throw new IllegalArgumentException("owner must not be null");
        if (branch == null) throw new IllegalArgumentException("branch must not be null");
        if (type == null) throw new IllegalArgumentException("type must not be null");
        if (balance < 0) throw new IllegalArgumentException("balance must be >= 0");

        this.id = id;
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.branch = branch;
        this.type = type;
        this.balance = balance;
    }

    public long getId() { return id; }

    public String getAccountNumber() { return accountNumber; }

    public Customer getOwner() { return owner; }

    public Branch getBranch() { return branch; }

    public AccountType getType() { return type; }

    public double getBalance() { return balance; }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", number='" + accountNumber + '\'' +
                ", type=" + type +
                ", owner=" + owner +
                ", branch=" + branch +
                ", balance=" + String.format("%.2f", balance) +
                '}';
    }
}
