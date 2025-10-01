package com.example.lab7;

import android.widget.EditText;

public class User {
    //Attribute
    String NameUser;
    String stuDentID;


    public User(String nameUser) {
        this.NameUser = nameUser;
    }

    public User(EditText nameUser) {
    }

    //getter
    public String getNameUser() {
        return NameUser;
    }

    public void setNameUser(String nameUser) {
        this.NameUser = nameUser;
    }

    public String getIdUser() {
        return stuDentID;
    }

    public void setIdUser(String idUser) {
        this.stuDentID = idUser;
    }

}

