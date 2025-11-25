package ua.model;


public record Branch(long id, String name, String location) {

    public Branch {
        if (id <= 0) {
            throw new IllegalArgumentException("id must be > 0");
        }
        if (isBlank(name)) {
            throw new IllegalArgumentException("name must not be blank");
        }
        if (isBlank(location)) {
            throw new IllegalArgumentException("location must not be blank");
        }
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
