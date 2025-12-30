package com.example.taskmanager.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String name;
    private String email;

    //Getters and Setters
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }

    public void setName(String name){
         this.name = name;
    }
    public void setEmail(String email){
        this.email = email;
    }
}


