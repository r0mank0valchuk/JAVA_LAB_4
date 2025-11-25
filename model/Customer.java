package ua.model;


public record Customer(long id, String firstName, String lastName, String email) {

    public Customer {
        if (id <= 0) {
            throw new IllegalArgumentException("id must be > 0");
        }
        if (isBlank(firstName)) {
            throw new IllegalArgumentException("firstName must not be blank");
        }
        if (isBlank(lastName)) {
            throw new IllegalArgumentException("lastName must not be blank");
        }
        if (isBlank(email) || !email.contains("@")) {
            throw new IllegalArgumentException("email must be valid");
        }
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
