
package com.gautam.cherish;

import java.util.Scanner;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.gautam.cherish.database.DatabaseManager;
import com.gautam.cherish.exception.CherishException;
import com.gautam.cherish.model.Memory;
import com.gautam.cherish.model.Mood;
import com.gautam.cherish.repository.MemoryRepository;
import com.gautam.cherish.repository.SqliteMemoryRepository;
import com.gautam.cherish.service.Journal;

public class Main {

    private static final Logger logger =
            LoggerFactory.getLogger(Main.class);
            

    public static void main(String[] args) {

        logger.info("Cherish application starting");

        try {
            DatabaseManager.createTable();
            logger.info("Database initialized successfully");

        } catch (SQLException e) {
            logger.error("Could not initialize database", e);
            return;
        }

        Scanner sc = new Scanner(System.in);

        MemoryRepository repository = new SqliteMemoryRepository();
        Journal journal = new Journal(repository);

        int choice = -1;

        while (choice != 0) {

            Prompts.showMenu();
            System.out.print("Choose: ");
            choice = Prompts.askMenu(sc);

            switch (choice) {

                case 1:
                    boolean memoryCreated = false;

                    while (!memoryCreated) {

                        String title = Prompts.askString(sc, "Title: ");
                        String date = Prompts.askString(sc, "Date: ");
                        String place = Prompts.askString(sc, "Place: ");

                        Mood mood = null;
                        boolean validMood = false;

                        while (!validMood) {
                            try {
                                int moodChoice = Integer.parseInt(
                                        Prompts.askString(sc, "Choose Mood (1 - 5): ")
                                );

                                if (moodChoice > 0 && moodChoice <= 5) {
                                    mood = Mood.values()[moodChoice - 1];
                                    validMood = true;
                                } else {
                                    System.out.println("Enter a number between 1-5!");
                                }

                            } catch (NumberFormatException e) {
                                System.out.println("Enter a Valid Number!");
                            }
                        }

                        String favouriteInput = Prompts.askString(
                                sc, "Is this a favourite? (yes/no): "
                        );

                        while (!favouriteInput.equalsIgnoreCase("yes")
                                && !favouriteInput.equalsIgnoreCase("no")) {

                            System.out.println("Please Enter Yes or No");

                            favouriteInput = Prompts.askString(
                                    sc, "Is this a favourite? (yes/no): "
                            );
                        }

                        boolean favourite =
                                favouriteInput.equalsIgnoreCase("yes");

                        try {
                            Memory memory = new Memory(
                                    title, date, place, mood, favourite
                            );

                            journal.addMemory(memory);
                            memoryCreated = true;

                            logger.info("Memory created: {}", title);
                            System.out.println("Memory Created Successfully!");

                        } catch (CherishException e) {
                            logger.warn("Memory validation failed: {}", e.getMessage());
                            System.out.println(e.getMessage());
                        }
                    }

                    break;

                case 2:
                    journal.printAll();
                    break;

                case 3:
                    String keyword = Prompts.askString(sc, "Enter keyword: ");
                    journal.findByKeyword(keyword);
                    break;

                case 4:
                    journal.printRandomFavourite();
                    break;

                case 5:
                    System.out.println("Total memories: " + journal.size());
                    break;

                case 0:
                    journal.saveMemories();
                    logger.info("Cherish application shutting down");
                    System.out.println("Thank you for using CHERISH!");
                    break;

                default:
                    logger.warn("Invalid menu choice: {}", choice);
                    System.out.println("Enter a Valid Choice!");
            }
        }

        sc.close();
    }
}
