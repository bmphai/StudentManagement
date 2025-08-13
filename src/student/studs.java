/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package student;

import java.util.ArrayList;
import java.util.Scanner;


public class studs{
  private ArrayList<Cstud> studs = new ArrayList<>();
  private ArrayList<Integer> allgrades = new ArrayList<>();
  private int option, choice, age, grades;
  private String name, ID;
  Scanner obj = new Scanner(System.in);
     
    public void addStudent(Cstud stud){
        studs.add(stud);
        allgrades.add(stud.getGrades());
        System.out.println(stud.getName()+" (ID: "+stud.getId()+" )has been added, the student is "+stud.getAge());
    }
 
    public void removeStudent(String name){
    boolean found = false;
    
    for (int i = 0; i < studs.size();i++){
      if (studs.get(i).getName().equalsIgnoreCase(name)){
        System.out.println(studs.get(i).getName()+" has been removed");
        studs.remove(i);
        allgrades.remove(i);
        found = true;
        break;
      }
    }
    if(!found)
    {System.out.println(name+" is not registered with us!!");}
    
    }
        public void listStudents(){
        if (studs.isEmpty()){
            System.out.println("We do not have any Student in our database");
        }else
        {
            int i = 1;
            for (Cstud b: studs){
                System.out.println(i+" "+b.getName());
                i++;
            }
        }
    }
         
          public void GetAverage(){
              int sum = 0;
              int average = 0;
              for (int i = 0; i < allgrades.size(); i++){
                  sum += allgrades.get(i);
              }
          average = sum /allgrades.size();
              System.out.println("The average for all the students is:"+average);
        }
          public void editStudents(){
                System.out.println("Below you will find a list of all the students please enter the number of the one you would like to edit");
                listStudents();
                System.out.println("Please pick a number: ");
                option = obj.nextInt();
                obj.nextLine();
                if (option < 0 || option >studs.size() ){
                    System.out.println("Invalid index!!!!");
                    return;
                }
                System.out.println("What would you like to edit (1.Edit the name, 2.edit student ID, 3.edit age, 4. edit mark, 5 edit everything");
                System.out.println("Please enter choice");
                int choice = obj.nextInt();
                obj.nextLine();
                int a;
                switch (choice){
                    case 1:
                        System.out.println("Please enter the new name");
                        name = obj.nextLine();
                         a = option - 1;
                        studs.get(a).setName(name);
                        System.out.println("You have successfuly change your name to: "+name);
                        System.out.println("");
                        break;
                    case 2:
                        System.out.println("Please enter the new ID");
                        ID = obj.nextLine();
                        a = option - 1;
                        studs.get(a).setId(ID);
                        System.out.println("You have successfuly changed the student ID to: "+ID);
                        break;
                    case 3:
                        System.out.println("Please enter the corrected age");
                        age = obj.nextInt();
                        a = option - 1;
                        studs.get(a).setAge(age);
                        System.out.println("You have successfuly edited the age to: "+age);
                        break;
                    case 4:
                        System.out.println("Please enter the correct mark");
                        grades = obj.nextInt();
                        a = option - 1;
                        studs.get(a).setGrades(grades);
                        System.out.println("You have successfuly edited the mark to: "+grades);
                        break;
                    case 5:
                        System.out.println("If you would like to edit everything it is advisable that you delete the student and create new student");
                        break;
                    default:
                        System.out.println("Incorrect option picked start over ");
                }
                
           }
          
        
}
