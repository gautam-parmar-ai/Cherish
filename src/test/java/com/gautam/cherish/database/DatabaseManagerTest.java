
package com.gautam.cherish.database;

import org.junit.jupiter.api.Test;
import java.sql.Connection;

import static org.junit.jupiter.api.Assertions.*;

public class DatabaseManagerTest {

    @Test
    public void testDatabaseConnection() throws Exception {

        try (Connection connection = DatabaseManager.connect()) {
            assertNotNull(connection);
            assertFalse(connection.isClosed());
        }
    }

    @Test
    public void testCreateTable() throws Exception {

        DatabaseManager.createTable();

        try (Connection connection = DatabaseManager.connect()) {

            var result = connection.getMetaData()
                    .getTables(null, null, "memories", null);

            assertTrue(result.next());
        }
    }
}
