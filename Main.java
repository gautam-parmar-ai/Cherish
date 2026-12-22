import java.util.Scanner;
public class Main {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Journal journal = new Journal();
        int choice = -1;


        while(choice !=0 ){
            Prompts.showMenu();
            System.out.print("Choose: ");
            choice = Prompts.askMenu(sc);
            switch (choice) {
                case 1:
                    String title = Prompts.askString(sc, "Title: ");
                    String date = Prompts.askString(sc, "Date: ");
                    String place = Prompts.askString(sc, "Place: ");
                    String mood = Prompts.askString(sc, "Mood: ");
                    String favouriteInput = Prompts.askString(sc, "Is this a favourite? (yes/no): ");
                    boolean favourite = favouriteInput.equalsIgnoreCase("yes");
                    Memory memory = new Memory(title, date, place, mood, favourite);
                    journal.addMemory(memory);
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
                    break;

                default:
                    System.out.println("Enter a Valid Choice!");
            }
        }
    }
    
}


