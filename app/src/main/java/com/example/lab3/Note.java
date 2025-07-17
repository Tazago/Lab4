package com.example.lab3;

public class Note {
    String title;
    String context;
    String createdDate;

    public void getSummary(){
        System.out.println(title);
        System.out.println(context);
        System.out.println(createdDate);
    }
}
