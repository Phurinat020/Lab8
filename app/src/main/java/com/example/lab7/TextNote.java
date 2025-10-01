package com.example.lab7;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TextNote extends Note {
    public String setTextContent;
    //Attribute
    private String textContent;

    public TextNote() {

    }

    public TextNote(String title, Date createdDate, String content) {
        super();
        textContent = content;

    }


    //setter method
    public void setTextContent(String inputText){
        this.textContent = inputText;

    }

    //getter method
    public String getTextContent(){
        return textContent;

    }


    //method
    String display() {
        //System.out.println("Title : " + title );
        return "Title : " + title +
                "\nItemList : " + textContent +
                "\nDate : " + createdDate +
                "\nOwner : " + (owner != null ? owner.getNameUser() : "Phurinat");
    }
}
