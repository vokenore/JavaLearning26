package com.vokennore.config;

import org.testcontainers.postgresql.PostgreSQLContainer;

public final class SharedPostgres {

    private static final PostgreSQLContainer CONTAINER =
            new PostgreSQLContainer("postgres:16")
                    .withDatabaseName("testdb")
                    .withUsername("test")
                    .withPassword("test");

    static {
        CONTAINER.start();
    }

    private SharedPostgres() {
    }

    public static String url() {
        return CONTAINER.getJdbcUrl();
    }

    public static String username() {
        return CONTAINER.getUsername();
    }

    public static String password() {
        return CONTAINER.getPassword();
    }
}
