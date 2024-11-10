package cz.cvut.fel.ear.helpdesk.environment;

import cz.cvut.fel.ear.helpdesk.model.Customer;
import cz.cvut.fel.ear.helpdesk.model.Issue;
import cz.cvut.fel.ear.helpdesk.model.User;

import java.time.OffsetDateTime;
import java.util.Random;

public class Generator {
    private static final Random RAND = new Random();

    public static int randomInt() {
        return RAND.nextInt();
    }

    public static int randomInt(int max) {
        return RAND.nextInt(max);
    }

    public static int randomInt(int min, int max) {
        assert min >= 0;
        assert min < max;

        int result;
        do {
            result = randomInt(max);
        } while (result < min);
        return result;
    }

    public static boolean randomBoolean() {
        return RAND.nextBoolean();
    }

    public static User generateUser() {
        Random random = new Random();
        StringBuilder numberString = new StringBuilder();

        for (int i = 0; i < 9; i++) {
            numberString.append(random.nextInt(10)); // Generates a number between 0 and 9
        }
        final User user = new User();
        user.setFirstName("FirstName" + randomInt());
        user.setLastName("LastName" + randomInt());
        user.setEmail("username" + randomInt() + "@kbss.felk.cvut.cz");
        user.setPassword(Integer.toString(randomInt()));

        user.setPhoneNumber(numberString.toString());
        return user;
    }
    public static Issue generateIssue() {
        final Issue issue = new Issue();
        issue.setDescription("Test Issue " + System.currentTimeMillis());
        issue.setCreatedAt(OffsetDateTime.now());
        issue.setCustomer(generateCustomer());
        issue.setName("TestIssue");
        issue.setDeadline(OffsetDateTime.MAX);
        issue.setPriority(1);

        return issue;
    }
    public static Customer generateCustomer() {
        final Customer customer = new Customer();
        customer.setId(generateRandomId());
        customer.setUser(new User());
        return customer;
    }
    public static Long generateRandomId() {
        return (long) (Math.random() * 1_000_000);
    }
}
