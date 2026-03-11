/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mygoaltracker.domain;

import java.time.LocalDate;

/**
 *
 * @author CYBER CAFE
 */
public class GoalTracker  {
private int id;
private String userId;
private String goalTitle;
private String goalDescription;
private LocalDate startDate;
private LocalDate endDate;
private String Status;

public GoalTracker(){
  
}  
public GoalTracker(int id,String userId,String goalTitle,String goalDescription,LocalDate startDate,LocalDate endDate,String Status) {
this.id = id;
this.userId = userId;   
this.goalTitle=goalTitle;
this.goalDescription=goalDescription;
this.startDate=startDate;
this.endDate=endDate;
this.Status=Status;
}
public GoalTracker(String goalTitle, String goalDescription, LocalDate startDate, LocalDate endDate, String status) {
    this.goalTitle = goalTitle;
    this.goalDescription = goalDescription;
    this.startDate = startDate;
    this.endDate = endDate;
    this.Status = status;
}
public void setID(int id){
this.id=id;
}
public int getID(){
return id;
}
public void setUserId(String userId){
this.userId=userId;
}
public String getUserId(){
return userId;
}

public void setGoalTitle(String goalTitle){
this.goalTitle=goalTitle;
}
public String getGoalTitle(){
return goalTitle;
}
public void setGoalDescritpion(String goalDescription){
this.goalDescription=goalDescription;
}
public String getGoalDescription(){
return goalDescription;
}
public void setStartDate(LocalDate startDate){
this.startDate=startDate;
}
public LocalDate getStartDate(){
return startDate;   
}
public void setEndDate(LocalDate endDate){
this.endDate=endDate;
}
public LocalDate getEndDate() {
 return endDate;
}
public void setStatus(String Status){
this.Status=Status;
}
public String getStatus(){
    return Status;
}
        
}
