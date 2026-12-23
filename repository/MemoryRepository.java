package repository;

import java.util.List;

import exception.CherishException;
import model.Memory;

import java.io.IOException;

public interface MemoryRepository {
    
    void save(List<Memory> memories) throws IOException;

    List<Memory> load() throws IOException, CherishException;

    
} 
