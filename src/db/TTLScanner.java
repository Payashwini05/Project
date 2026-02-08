package db;

public class TTLScanner implements Runnable {

    private final InMemoryDatabase<?> db;

    public TTLScanner(InMemoryDatabase<?> db) {
        this.db = db;
    }

    @Override
    public void run() {
        while (true) {

            db.getStore().entrySet().removeIf(entry ->
                    entry.getValue().expiryTime != -1 &&
                            entry.getValue().expiryTime < System.currentTimeMillis()
            );

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}
