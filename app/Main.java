package ua.app;

import ua.model.*;
import ua.repo.GenericRepository;
import ua.repo.IdentityExtractor;
import ua.util.LoggerUtil;

import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        LoggerUtil.configureGlobalLogging();
        LOGGER.info("=== Starting Lab 4 Demo ===");

        GenericRepository<Customer> customerRepo =
                new GenericRepository<>(Customer::id);

        GenericRepository<Branch> branchRepo =
                new GenericRepository<>(Branch::id);

        GenericRepository<Account> accountRepo =
                new GenericRepository<>(Account::getId);

        GenericRepository<TransactionType> txTypeRepo =
                new GenericRepository<>(TransactionType::name);

        Customer c1 = new Customer(1L, "Nastia", "Kosh", "nastia@example.com");
        Customer c2 = new Customer(2L, "Oleg", "Koshovyi", "oleg@example.com");
        Customer cDuplicate = new Customer(1L, "Duplicate", "Customer", "dup@example.com"); // same id as c1

        Branch b1 = new Branch(100L, "Central", "Kyiv");
        Branch b2 = new Branch(101L, "Left Bank", "Kyiv");

        Account a1 = new Account(10L, "CHK-001", c1, b1, AccountType.CHECKING, 1000.0);
        Account a2 = new Account(11L, "SVG-001", c1, b1, AccountType.SAVINGS, 5000.0);
        Account a3 = new Account(12L, "CRD-001", c2, b2, AccountType.CREDIT, 2000.0);

        LOGGER.info("Adding customers to repository...");
        customerRepo.add(c1);
        customerRepo.add(c2);
        customerRepo.add(cDuplicate); 

        LOGGER.info("Adding branches to repository...");
        branchRepo.add(b1);
        branchRepo.add(b2);

        LOGGER.info("Adding accounts to repository...");
        accountRepo.add(a1);
        accountRepo.add(a2);
        accountRepo.add(a3);

        LOGGER.info("Adding transaction types to repository...");
        for (TransactionType type : TransactionType.values()) {
            txTypeRepo.add(type);
        }

        // --- Show all customers ---
        LOGGER.info("All customers in repository:");
        for (Customer c : customerRepo.getAll()) {
            LOGGER.info(c.toString());
        }

        // --- Demonstrate findByIdentity ---
        LOGGER.info("Searching for customer with id=1...");
        Optional<Customer> foundCustomer = customerRepo.findByIdentity(1L);
        foundCustomer.ifPresentOrElse(
                c -> LOGGER.info("Found customer: " + c),
                () -> LOGGER.warning("Customer with id=1 not found")
        );

        LOGGER.info("Searching for branch with id=101...");
        branchRepo.findByIdentity(101L).ifPresent(
                b -> LOGGER.info("Found branch: " + b)
        );

        LOGGER.info("Searching for account with id=12...");
        accountRepo.findByIdentity(12L).ifPresent(
                a -> LOGGER.info("Found account: " + a)
        );

        LOGGER.info("Searching for transaction type with identity='TRANSFER'...");
        txTypeRepo.findByIdentity("TRANSFER").ifPresent(
                t -> LOGGER.info("Found transaction type: " + t)
        );

        LOGGER.info("Checking behavior with duplicates (customer id=1):");
        List<Customer> allCustomers = customerRepo.getAll();
        for (Customer c : allCustomers) {
            LOGGER.info("Repository entry: " + c);
        }

        LOGGER.info("Repository sizes: customers=" + customerRepo.size() +
                ", branches=" + branchRepo.size() +
                ", accounts=" + accountRepo.size() +
                ", txTypes=" + txTypeRepo.size());

        LOGGER.info("=== Lab 4 Demo finished ===");
    }
}
