package com.gautam.cherish.repository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Files;
import java.nio.file.Path;
import com.gautam.cherish.model.Memory;
import com.gautam.cherish.model.Mood;
import java.util.List;
import java.io.IOException;
import com.gautam.cherish.exception.CherishException;

import static org.junit.jupiter.api.Assertions.*;
public class FileMemoryRepositoryTest {

    @TempDir
    Path tempDir;

    @Test
    public void testSaveMemory() throws IOException, CherishException{
        Path testFile = tempDir.resolve("test-memories.txt");
        FileMemoryRepository repository = new FileMemoryRepository(testFile.toString());
         Memory memory = new Memory( "First Day in Verona!",
        "2026-12-23",
        "Verona",
        Mood.GOLDEN,
        true);
        repository.save(List.of(memory));
        assertTrue(Files.exists(testFile));
        String content = Files.readString(testFile);
        assertTrue(content.contains("First Day in Verona!"));
    }
    
    @Test
    public void testLoadMemory() throws IOException, CherishException {
        Path testFile = tempDir.resolve("test-load-memories.txt");
        FileMemoryRepository repository = new FileMemoryRepository(testFile.toString());
        Memory memory = new Memory(
        "First Day in Verona!",
        "2026-12-23",
        "Verona",
        Mood.GOLDEN,
        true);
        repository.save(List.of(memory));
        List<Memory> loadedMemories = repository.load();
        assertEquals(1, loadedMemories.size());
        assertEquals("First Day in Verona!", loadedMemories.get(0).getTitle());
    
    }
    @Test
    public void testLoadMultipleMemories() throws IOException, CherishException {
        Path testFile = tempDir.resolve("multiple-memories.txt");
        FileMemoryRepository repository = new FileMemoryRepository(testFile.toString());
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
            "Padova",
            Mood.COZY,
            false
            );
                repository.save(List.of(memory1, memory2));
                List<Memory> loadedMemories = repository.load();
                assertEquals(2, loadedMemories.size());

                assertEquals("First Day in Verona!", loadedMemories.get(0).getTitle());
                assertEquals("Coffee with Friends", loadedMemories.get(1).getTitle());
    }
}
