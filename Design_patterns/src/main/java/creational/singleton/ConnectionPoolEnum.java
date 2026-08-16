package creational.singleton;

public enum ConnectionPoolEnum {
    INSTANCE;

    private int connectionCount;

    ConnectionPoolEnum() {
        System.out.println("Connection pool created");
        connectionCount = 10;
    }

    public void getConnection() {
        System.out.println("Getting connection...");
    }

    public int getConnectionCount() {
        return connectionCount;
    }
}
