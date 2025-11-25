package ua.repo;


@FunctionalInterface
public interface IdentityExtractor<T> {
    Object getIdentity(T obj);
}
