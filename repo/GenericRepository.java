package ua.repo;

import java.util.*;
import java.util.logging.Logger;

public class GenericRepository<T> {

    private static final Logger LOGGER = Logger.getLogger(GenericRepository.class.getName());

    private final Map<Object, T> storage = new LinkedHashMap<>();
    private final IdentityExtractor<T> identityExtractor;

    public GenericRepository(IdentityExtractor<T> identityExtractor) {
        this.identityExtractor = Objects.requireNonNull(identityExtractor, "identityExtractor must not be null");
    }

    public void add(T obj) {
        Objects.requireNonNull(obj, "Object to add must not be null");
        Object id = identityExtractor.getIdentity(obj);
        if (storage.containsKey(id)) {
            LOGGER.warning(() -> "Duplicate identity detected: " + id + ", overwriting existing value");
        } else {
            LOGGER.info(() -> "Adding new entity with id=" + id);
        }
        storage.put(id, obj);
    }

    public boolean removeByIdentity(Object id) {
        if (storage.containsKey(id)) {
            storage.remove(id);
            LOGGER.info(() -> "Removed entity with id=" + id);
            return true;
        } else {
            LOGGER.warning(() -> "No entity found with id=" + id + " to remove");
            return false;
        }
    }

    public java.util.Optional<T> findByIdentity(Object id) {
        return java.util.Optional.ofNullable(storage.get(id));
    }

    public java.util.List<T> getAll() {
        return new java.util.ArrayList<>(storage.values());
    }

    public int size() {
        return storage.size();
    }
}
