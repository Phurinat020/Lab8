package com.example.lab7;

import java.util.Date;

public abstract class Note {
    //Attribute
    protected String title;
    /*  protected String context;*/
    protected Date createdDate;
    protected User owner;


    //getter method
    public String getTitle(){
        return title;
    }
    public Date getCreatedDate(){
        return createdDate;

    }
    public User getOwner() {
        return owner;
    }


    //setter method
    public void setTitle(String newTitle){
        this.title = newTitle;
    }
    public void setCreatedDate(Date newCreatedDate){
        this.createdDate = newCreatedDate;
    }
    public void setOwner(User owner) {
        this.owner = owner;
    }

    //Method
    abstract String display();

    // System.out.println(title+":"+("+createdDate+")");

}
