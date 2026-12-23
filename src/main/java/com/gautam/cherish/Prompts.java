
package com.gautam.cherish;
import java.util.Scanner;
public class Prompts {
    
    public static String askString(Scanner sc, String prompt){
        System.out.print(prompt);
        return sc.nextLine().trim();
    
    }
    public static int askMenu(Scanner sc){
        while(true){
            if(sc.hasNextInt()){
               int choice =  sc.nextInt();
               sc.nextLine();
                if(choice >= 0 && choice <= 5){
                    return choice;
                }
                else{
                    System.out.println("Enter a valid choice!!");
                }
            }
            else{
                System.out.println("Enter a valid Choice");
                sc.nextLine();
            }
            
        }
    }
    public static void showMenu(){
    System.out.println("========= CHERISH v0.1 =========");
    System.out.println("1. Add a memory");
    System.out.println("2. Show all memories");
    System.out.println("3. Search memories by word");
    System.out.println("4. Show me a random favorite");
    System.out.println("5. How many memories do we have?");
    System.out.println("0. Exit");
}
}
