
package com.gautam.cherish.repository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.io.TempDir;

import com.gautam.cherish.database.DatabaseManager;
import com.gautam.cherish.model.Memory;
import com.gautam.cherish.model.Mood;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SqliteMemoryRepositoryTest {

    @TempDir
    Path tempDir;

    private SqliteMemoryRepository repository;

    @BeforeEach
    public void setUp() throws Exception {

        String databasePath = tempDir.resolve("test.db").toString();

        DatabaseManager.setUrl("jdbc:sqlite:" + databasePath);
        DatabaseManager.createTable();

        repository = new SqliteMemoryRepository();
    }

    @Test
    public void testSaveAndLoadMemory() throws Exception {

        Memory memory = new Memory(
                "First Day in Verona!",
                "2026-12-23",
                "Verona",
                Mood.GOLDEN,
                true
        );

        repository.save(List.of(memory));

        List<Memory> loaded = repository.load();

        assertEquals(1, loaded.size());
        assertEquals("First Day in Verona!", loaded.get(0).getTitle());
        assertEquals(Mood.GOLDEN, loaded.get(0).getMood());
        assertTrue(loaded.get(0).isFavourite());
    }

    @Test
    public void testLoadMultipleMemories() throws Exception {

        Memory memory1 = new Memory(
                "First Day in Verona!",
                "2026-12-23",
                "Verona",
                Mood.GOLDEN,
                true
        );

        Memory memory2 = new Memory(
                "Coffee with Friends",
                "2026-12-24",
                "Verona",
                Mood.COZY,
                false
        );

        repository.save(List.of(memory1, memory2));

        List<Memory> loaded = repository.load();

        assertEquals(2, loaded.size());
        assertEquals("First Day in Verona!", loaded.get(0).getTitle());
        assertEquals("Coffee with Friends", loaded.get(1).getTitle());
    }

    @Test
    public void testSaveReplacesExistingMemories() throws Exception {

        Memory memory1 = new Memory(
                "First Day in Verona!",
                "2026-12-23",
                "Verona",
                Mood.GOLDEN,
                true
        );

        Memory memory2 = new Memory(
                "Coffee with Friends",
                "2026-12-24",
                "Verona",
                Mood.COZY,
                false
        );

        // First save: two memories.
        repository.save(List.of(memory1, memory2));

        // Second save: only one memory.
        repository.save(List.of(memory2));

        // Load the database again.
        List<Memory> loaded = repository.load();

        assertEquals(1, loaded.size());
        assertEquals("Coffee with Friends", loaded.get(0).getTitle());
    }
}
