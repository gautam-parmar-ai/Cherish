
package com.gautam.cherish.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {

    private static String url = "jdbc:sqlite:cherish.db";

    public static void setUrl(String databaseUrl) {
        url = databaseUrl;
    }

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }

    public static void createTable() throws SQLException {

        String sql = """
                CREATE TABLE IF NOT EXISTS memories (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    title TEXT NOT NULL,
                    date TEXT NOT NULL,
                    place TEXT NOT NULL,
                    mood TEXT NOT NULL,
                    favourite INTEGER NOT NULL
                );
                """;

        try (Connection connection = connect();
             Statement statement = connection.createStatement()) {

            statement.execute(sql);
        }
    }
}
