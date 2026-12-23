package com.gautam.cherish.repository;
import java.util.List;

import com.gautam.cherish.exception.CherishException;
import com.gautam.cherish.model.Memory;

import java.io.IOException;

public interface MemoryRepository {
    
    void save(List<Memory> memories) throws IOException;

    List<Memory> load() throws IOException, CherishException;

    
} 
