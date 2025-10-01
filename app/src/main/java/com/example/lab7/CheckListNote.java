package com.example.lab7;

import java.util.ArrayList;
import java.util.List;

public class CheckListNote extends Note {
    //Attribute
    private List<String> itemList;

    //getter method
    public List<String> getitemlist(){
        return itemList;

    }



    //setter method
    public void setItemList(List<String> inputText){
        this.itemList = itemList;

    }
    @Override
    String display() {

        return title + " + createdDate + ";
    }
}
