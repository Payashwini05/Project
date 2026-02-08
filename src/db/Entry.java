package db;

public class Entry<T> {
    public T value;
    public long expiryTime;

    public Entry(T value, long expiryTime) {
        this.value = value;
        this.expiryTime = expiryTime;
    }
}
