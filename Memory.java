public class Memory{

private String title;
private String date;
private String place;
private String mood;
private boolean favourite;


//Getrs And Setrss

public String getTitle(){
    return title;
}
public void setTitle(String title){
    this.title = title;
}

public String getDate(){
    return date;
}
public void setDate(String date){
    this.date = date;
}

public String getPlace(){
    return place;
}
public void setPlace(String place){
    this.place = place;
}

public String getMood(){
    return mood;
}
public void setMood(String mood){
    this.mood = mood;
}

public boolean isFavourite(){
    return favourite;
}
public void setFavourite(boolean favourite) {
    this.favourite = favourite;
}

public Memory(String title, String date, String place, String mood, boolean favourite){
    this.title = title;
    this.date = date;
    this.place = place;
    this.mood = mood;
    this.favourite = favourite;
}

public String summary(){
    String star = favourite ? "*" : "";
    return "- " + title + " ( " + date + " ) " + " @ " + place + " [ " + mood.toLowerCase() + " ] " + star;
}

}
