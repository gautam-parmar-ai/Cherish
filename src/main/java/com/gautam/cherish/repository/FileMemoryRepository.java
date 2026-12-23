package com.gautam.cherish.repository;
import java.util.List;
import java.io.IOException;

import com.gautam.cherish.model.Memory;
import com.gautam.cherish.model.Mood;
import com.gautam.cherish.exception.CherishException;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

public class FileMemoryRepository implements MemoryRepository{
    @Override
    public void save(List<Memory> memories) throws IOException {
       try(BufferedWriter writer = 
        new BufferedWriter(new FileWriter(fileName))
       ) {
            for(Memory memory : memories){
                String line = memory.getTitle() + "|" +  memory.getDate() + "|" +  memory.getPlace() + "|" +  memory.getMood() + "|" +  memory.isFavourite();
                writer.write(line);
                writer.newLine();
            }
       }
    }

    @Override
    public List<Memory> load() throws IOException, CherishException{
       List<Memory> memories = new ArrayList<>();
       try(BufferedReader reader = new BufferedReader(new FileReader(fileName))){
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split("\\|");
            Mood mood = Mood.valueOf(parts[3]);
            boolean favourite = Boolean.parseBoolean(parts[4]);
            Memory memory = new Memory(parts[0],parts[1], parts[2], mood, favourite);
            memories.add(memory);
        }
       }
       catch(FileNotFoundException e){
        System.out.println("Creating Journal!");
        
       }
       return memories;
    }
    private String fileName;
    public FileMemoryRepository(){
        
        this.fileName = "memories.txt";
    }
    public FileMemoryRepository(String fileName){
        this.fileName = fileName;
    }
    
}
