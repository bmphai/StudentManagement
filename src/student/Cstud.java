/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package student;

import java.util.ArrayList;

/**
 *
 * @author Studio20-11
 */
public class Cstud {
      private String name,ID;
      int age, grades; 
    
    public Cstud(String name, String ID, int age, int grades){
        this.name = name;
       this.ID = ID;
       this.age = age;
       this.grades = grades;
    }
  
    public String getName(){
        return name;
    }
    public String getId(){
        return ID;
    }
    public int getAge(){
        return age;
    }
    public int getGrades(){
        return grades;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public void setId(String ID){
        this.ID = ID;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setGrades(int grades)
    {
        this.grades = grades;
    }
}
