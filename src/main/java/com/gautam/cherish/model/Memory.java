package com.gautam.cherish.model;

import com.gautam.cherish.exception.CherishException;

public class Memory{

private String title;
private String date;
private String place;
private Mood mood;
private boolean favourite;


//Getrs And Setrss

public String getTitle(){
    return title;
}
public void setTitle(String title) throws CherishException{
   
   if(title.trim().isEmpty()){
    throw new CherishException("Title can not be left empty!");
   }
   this.title = title;
}

public String getDate(){
    return date;
}
public void setDate(String date) throws CherishException{
    if (date.trim().isEmpty()) {
        throw new CherishException("Date can not be left empty!");
    }
    this.date = date;
}

public String getPlace(){
    return place;
}
public void setPlace(String place) throws CherishException{
    if (place.trim().isEmpty()) {
        throw new CherishException("Place can not be left empty!");
        
    }
    this.place = place;
}

public Mood getMood(){
    return mood;
}
public void setMood(Mood mood) throws CherishException{
    if (mood == null) {
        throw new CherishException("Select a mood!");
        
    }
    this.mood = mood;
}

public boolean isFavourite(){
    return favourite;
}
public void setFavourite(boolean favourite) {
    this.favourite = favourite;
}

public Memory(String title, String date, String place, Mood mood, boolean favourite) throws CherishException{
    this.setTitle(title);
    this.setDate(date);
    this.setPlace(place);
    this.setMood(mood);
    this.favourite = favourite;
}

public String summary(){
    String star = favourite ? "*" : "";
    return "- " + title + " ( " + date + " ) " + " @ " + place + " [ " + mood.name().toLowerCase() + " ] " + star;
}

}
