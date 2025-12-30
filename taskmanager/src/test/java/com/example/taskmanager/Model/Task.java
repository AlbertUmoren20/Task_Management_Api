package com.example.taskmanager.Model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskId;

    
    private String title;
    private String status;
    @ManyToOne
    private String assignedUser;

    public String getTitle(){
        return title;
    }
    public String getStatus(){
        return status;
    }
    public String getAssignedUser(){
        return assignedUser;
    }

    public void setTitle(String title){
        this.title = title;
    }
    public void setStatus(String status){
        this.status = status;
    }
    public void setAssignedUser( String assignedUser){
        this.assignedUser = assignedUser;
    }
    
}
