
package com.gautam.cherish.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.gautam.cherish.exception.CherishException;
import com.gautam.cherish.model.Memory;
import com.gautam.cherish.repository.MemoryRepository;

public class Journal {

    private static final Logger logger =
            LoggerFactory.getLogger(Journal.class);

    private MemoryRepository repository;
    private List<Memory> memories;

    public Journal(MemoryRepository repository) {

        this.repository = repository;
        this.memories = new ArrayList<>();

        try {
            this.memories = repository.load();

            logger.info("Loaded {} memories", memories.size());

        } catch (IOException | CherishException e) {

            logger.error("Could not load memories", e);
        }
    }

    public void addMemory(Memory m) {

        memories.add(m);

        logger.info("Memory added: {}", m.getTitle());
    }

    public void printAll() {

        if (memories.isEmpty()) {
            System.out.println("There are no memories available right now!");
        } else {

            for (int i = 0; i < memories.size(); i++) {
                System.out.println(memories.get(i).summary());
            }
        }
    }

    public void findByKeyword(String keyword) {

        keyword = keyword.toLowerCase();

        boolean isFound = false;

        for (int i = 0; i < memories.size(); i++) {

            String title = memories.get(i).getTitle().toLowerCase();
            String place = memories.get(i).getPlace().toLowerCase();

            if (title.contains(keyword) || place.contains(keyword)) {

                System.out.println(memories.get(i).summary());
                isFound = true;
            }
        }

        if (!isFound) {
            System.out.println("No Memories found!");
        }
    }

    public int size() {
        return memories.size();
    }

    public void printRandomFavourite() {

        int favCount = 0;

        for (int i = 0; i < memories.size(); i++) {

            if (memories.get(i).isFavourite()) {
                favCount++;
            }
        }

        if (favCount == 0) {

            logger.warn("No favourite memories available");
            System.out.println("No Fav Memories!!");
            return;
        }

        int randomIndex = (int) (Math.random() * favCount);
        int seen = 0;

        for (int i = 0; i < memories.size(); i++) {

            if (memories.get(i).isFavourite()) {

                if (seen == randomIndex) {
                    System.out.println(memories.get(i).summary());
                    return;
                } else {
                    seen++;
                }
            }
        }
    }

    public void saveMemories() {

        try {

            repository.save(memories);

            logger.info("Successfully saved {} memories", memories.size());

            System.out.println("Memories saved successfully!");

        } catch (IOException e) {

            logger.error("Could not save memories", e);

            System.out.println("Could not save memories: " + e.getMessage());
        }
    }
}
