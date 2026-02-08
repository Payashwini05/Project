package db;

import exception.DatabaseStoppedException;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryDatabase<T> {

    private final Map<Integer, Entry<T>> store = new ConcurrentHashMap<>();
    private volatile boolean running = true;

    public synchronized void put(Integer key, T value, Long ttl) {
        if (!running)
            throw new DatabaseStoppedException("Database is stopped");

        long expiry = (ttl == null) ? -1 : System.currentTimeMillis() + ttl;
        store.put(key, new Entry<>(value, expiry));
    }

    public synchronized T get(Integer key) {
        Entry<T> entry = store.get(key);

        if (entry == null)
            return null;

        if (entry.expiryTime != -1 &&
                entry.expiryTime < System.currentTimeMillis()) {

            store.remove(key);
            return null;
        }
        return entry.value;
    }

    public synchronized void delete(Integer key) {
        if (!running)
            throw new DatabaseStoppedException("Database is stopped");

        store.remove(key);
    }

    public void stop() {
        running = false;
    }

    public void start() {
        running = true;
    }

    public Map<Integer, Entry<T>> getStore() {
        return store;
    }
}
