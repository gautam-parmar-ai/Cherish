
package com.gautam.cherish.repository;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.gautam.cherish.database.DatabaseManager;
import com.gautam.cherish.exception.CherishException;
import com.gautam.cherish.model.Memory;
import com.gautam.cherish.model.Mood;

public class SqliteMemoryRepository implements MemoryRepository {

    @Override
    public void save(List<Memory> memories) throws IOException {

        String sql = """
                INSERT INTO memories (title, date, place, mood, favourite)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseManager.connect()) {

            connection.setAutoCommit(false);

            try {
                // Remove the old records first.
                try (Statement deleteStatement = connection.createStatement()) {
                    deleteStatement.executeUpdate("DELETE FROM memories");
                }

                // Insert the current list of memories.
                try (PreparedStatement statement = connection.prepareStatement(sql)) {

                    for (Memory memory : memories) {
                        statement.setString(1, memory.getTitle());
                        statement.setString(2, memory.getDate());
                        statement.setString(3, memory.getPlace());
                        statement.setString(4, memory.getMood().name());
                        statement.setInt(5, memory.isFavourite() ? 1 : 0);

                        statement.addBatch();
                    }

                    statement.executeBatch();
                }

                // Save the transaction.
                connection.commit();

            } catch (SQLException e) {
                // Undo changes if something went wrong.
                connection.rollback();
                throw e;
            }

        } catch (SQLException e) {
            throw new IOException("Could not save memories to SQLite.", e);
        }
    }

    @Override
    public List<Memory> load() throws IOException, CherishException {

        List<Memory> memories = new ArrayList<>();

        String sql = "SELECT * FROM memories";

        try (Connection connection = DatabaseManager.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                String title = result.getString("title");
                String date = result.getString("date");
                String place = result.getString("place");

                Mood mood = Mood.valueOf(result.getString("mood"));

                boolean favourite = result.getInt("favourite") == 1;

                Memory memory = new Memory(
                        title, date, place, mood, favourite
                );

                memories.add(memory);
            }

        } catch (SQLException e) {
            throw new IOException("Could not load memories from SQLite.", e);
        }

        return memories;
    }
}
