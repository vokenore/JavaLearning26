package com.vokennore.jdbc;

import java.sql.Connection;
import java.sql.SQLException;

public class ManagedConnection {

    private final Connection connection;
    private final boolean transactional;

    public ManagedConnection(Connection connection, boolean transactional) {
        this.connection = connection;
        this.transactional = transactional;
    }

    public Connection getConnection() {
        return connection;
    }

    public boolean isTransactional() {
        return transactional;
    }

    public boolean isClosed() {
        try {
            return connection.isClosed();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void close() {
        try {
            if (!connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
