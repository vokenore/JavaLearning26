package com.vokennore.jdbc;

import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class ConnectionHolder {

    private final DataSource dataSource;
    private final Map<Thread, List<ManagedConnection>> connectionsByThread = new ConcurrentHashMap<>();

    @Autowired
    public ConnectionHolder(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Connection getConnection(boolean transactional) {
        Thread currentThread = Thread.currentThread();
        List<ManagedConnection> threadConnections = connectionsByThread
                .computeIfAbsent(currentThread, thread -> new CopyOnWriteArrayList<>());

        Optional<ManagedConnection> existingTransactional = threadConnections.stream()
                .filter(ManagedConnection::isTransactional)
                .findFirst();

        if (existingTransactional.isPresent()) {
            ManagedConnection managed = existingTransactional.get();
            if (managed.isClosed()) {
                throw new IllegalStateException(
                        "Transactional connection for thread " + currentThread.getName() + " was closed unexpectedly");
            }
            return managed.getConnection();
        }

        if (transactional) {
            ManagedConnection created = openConnection(true);
            threadConnections.add(created);
            return created.getConnection();
        }

        for (ManagedConnection managed : threadConnections) {
            if (!managed.isClosed()) {
                return managed.getConnection();
            }
        }

        ManagedConnection created = openConnection(false);
        threadConnections.add(created);
        return created.getConnection();
    }

    public void commit(Connection connection) {
        try {
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            release(connection);
        }
    }

    public void rollback(Connection connection) {
        try {
            connection.rollback();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            release(connection);
        }
    }

    private void release(Connection connection) {
        List<ManagedConnection> threadConnections = connectionsByThread.get(Thread.currentThread());
        if (threadConnections == null) {
            return;
        }
        threadConnections.removeIf(managed -> managed.getConnection() == connection);
        try {
            connection.close();
        } catch (SQLException ignored) {
        }
    }

    private ManagedConnection openConnection(boolean transactional) {
        try {
            Connection connection = dataSource.getConnection();
            connection.setAutoCommit(!transactional);
            return new ManagedConnection(connection, transactional);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @PreDestroy
    public void closeAll() {
        for (List<ManagedConnection> threadConnections : connectionsByThread.values()) {
            for (ManagedConnection managed : threadConnections) {
                managed.close();
            }
        }
        connectionsByThread.clear();
    }
}
