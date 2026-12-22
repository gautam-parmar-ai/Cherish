public class Journal {
    private Memory[] memories;
    private int count;

    public Journal(){
        
        this.memories = new Memory[20];
        this.count = 0;
    }
    public void addMemory(Memory m){
       if(count == memories.length){
            System.out.println("Your memories are full! ");
       }else{
       memories[count] = m;
       count++;
       }
    }
    public void printAll(){
        if(count == 0){
            System.out.println("There are no memories available right now!");
        }
        else{
           for(int i = 0; i < count; i++){
            System.out.println(memories[i].summary());
           }
        }
    }
    public void findByKeyword(String keyword){
        keyword = keyword.toLowerCase();
        boolean isFound = false;
        for(int i = 0; i < count; i++){
          String title =  memories[i].getTitle().toLowerCase();
          String place =  memories[i].getPlace().toLowerCase();
            if(title.contains(keyword) || place.contains(keyword)){
                System.out.println(memories[i].summary());
                isFound = true;
            }
        }
        if(isFound == false){
            System.out.println("No Memories found!");
        }
    }
    public int size(){
        return count;
    }
    public void printRandomFavourite(){
        int favCount = 0;
        for(int i = 0; i < count; i++){
            if(memories[i].isFavourite()){
                favCount++;
            }
        }
        if(favCount == 0){
            System.out.println("No Fav Memories!!");
            return;
        }
        int randomIndex = (int)(Math.random() * favCount);
        int seen = 0;
        for(int i = 0; i < count; i ++){
            if(memories[i].isFavourite()){
                if(seen == randomIndex){
                    System.out.println(memories[i].summary());
                    return;
                }
                else{
                    seen++;
                }
            }
        }

    }

    

}
