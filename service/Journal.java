package service;
import java.util.ArrayList;

import model.Memory;

public class Journal {
    private ArrayList<Memory> memories;

    public Journal(){
        this.memories = new ArrayList<>();
    }
    public void addMemory(Memory m){
       memories.add(m);
    }
    public void printAll(){
        if(memories.isEmpty()){
            System.out.println("There are no memories available right now!");
        }
        else{
           for(int i = 0; i < memories.size(); i++){
            System.out.println(memories.get(i).summary());
           }
        }
    }
    public void findByKeyword(String keyword){
        keyword = keyword.toLowerCase();
        boolean isFound = false;
        for(int i = 0; i < memories.size(); i++){
          String title =  memories.get(i).getTitle().toLowerCase();
          String place =  memories.get(i).getPlace().toLowerCase();
            if(title.contains(keyword) || place.contains(keyword)){
                System.out.println(memories.get(i).summary());
                isFound = true;
            }
        }
        if(isFound == false){
            System.out.println("No Memories found!");
        }
    }
    public int size(){
        return memories.size();
    }
    public void printRandomFavourite(){
        int favCount = 0;
        for(int i = 0; i < memories.size(); i++){
            if(memories.get(i).isFavourite()){
                favCount++;
            }
        }
        if(favCount == 0){
            System.out.println("No Fav Memories!!");
            return;
        }
        int randomIndex = (int)(Math.random() * favCount);
        int seen = 0;
        for(int i = 0; i < memories.size(); i ++){
            if(memories.get(i).isFavourite()){
                if(seen == randomIndex){
                    System.out.println(memories.get(i).summary());
                    return;
                }
                else{
                    seen++;
                }
            }
        }

    }

    

}
