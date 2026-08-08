package creational;

public class Singleton {
    public static class DatabaseConnection {

        private static volatile DatabaseConnection instance;
        private final String connectionId;

        // Private constructor prevents external instantiation
        private DatabaseConnection() {
            connectionId = "c-" + System.currentTimeMillis();
            System.out.println("Creating new connection: " + connectionId);
        }

        // Thread-safe lazy initialization (double-checked locking)
        public static DatabaseConnection getInstance() {
            if (instance == null) {
                synchronized (DatabaseConnection.class) {
                    if (instance == null) {
                        instance = new DatabaseConnection();
                    }
                }
            }
            return instance;
        }

        public void query(String sql) {
            System.out.println("[" + connectionId + "] Executing: " + sql);
        }

        public static void main(String[] args) {
            DatabaseConnection db1 = DatabaseConnection.getInstance();
            DatabaseConnection db2 = DatabaseConnection.getInstance();

            db1.query("SELECT * FROM users");
            db2.query("SELECT * FROM orders");

            // Proves both variables point to the SAME object
            System.out.println("Same instance? " + (db1 == db2));
        }
    }
}
