package ua.app;

import ua.model.*;
import ua.repo.GenericRepository;
import ua.util.LoggerUtil;

import java.util.logging.Logger;

public class TestRunner {

    private static final Logger LOGGER = Logger.getLogger(TestRunner.class.getName());

    public static void main(String[] args) {
        LoggerUtil.configureGlobalLogging();
        LOGGER.info("=== Starting Lab 4 TestRunner ===");

        testCustomerRepository();
        testAccountRepository();
        testEnumRepository();

        LOGGER.info("=== Lab 4 TestRunner finished ===");
    }

    private static void testCustomerRepository() {
        LOGGER.info("testCustomerRepository...");
        GenericRepository<Customer> repo = new GenericRepository<>(Customer::id);

        Customer c1 = new Customer(1L, "Test", "User", "test@example.com");
        Customer c2 = new Customer(2L, "Second", "User", "second@example.com");

        repo.add(c1);
        repo.add(c2);

        assertTrue(repo.size() == 2, "Customer repository should contain 2 items");
        assertTrue(repo.findByIdentity(1L).isPresent(), "Customer with id=1 should be present");
        assertTrue(repo.findByIdentity(3L).isEmpty(), "Customer with id=3 should not be present");

        // duplicate
        Customer cDuplicate = new Customer(1L, "Duplicate", "User", "dup@example.com");
        repo.add(cDuplicate);
        assertTrue(repo.size() == 2, "Customer repository should still contain 2 items after duplicate add");
    }

    private static void testAccountRepository() {
        LOGGER.info("testAccountRepository...");
        GenericRepository<Account> repo = new GenericRepository<>(Account::getId);

        Customer c = new Customer(1L, "Acc", "Owner", "acc@example.com");
        Branch b = new Branch(10L, "Branch", "City");

        Account a1 = new Account(100L, "ACC-100", c, b, AccountType.CHECKING, 1000.0);
        Account a2 = new Account(101L, "ACC-101", c, b, AccountType.SAVINGS, 2000.0);

        repo.add(a1);
        repo.add(a2);

        assertTrue(repo.size() == 2, "Account repository should contain 2 items");
        assertTrue(repo.findByIdentity(100L).isPresent(), "Account with id=100 should be present");
    }

    private static void testEnumRepository() {
        LOGGER.info("testEnumRepository...");
        GenericRepository<TransactionType> repo =
                new GenericRepository<>(TransactionType::name);

        for (TransactionType type : TransactionType.values()) {
            repo.add(type);
        }

        assertTrue(repo.size() == TransactionType.values().length,
                "Enum repository size should match number of enum constants");

        assertTrue(repo.findByIdentity("DEPOSIT").isPresent(),
                "DEPOSIT should be found in enum repository");
        assertTrue(repo.findByIdentity("UNKNOWN").isEmpty(),
                "UNKNOWN should not be found in enum repository");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            LOGGER.severe("TEST FAILED: " + message);
        } else {
            LOGGER.info("TEST PASSED: " + message);
        }
    }
}
