/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package student;

import java.util.Scanner;
import java.util.InputMismatchException;



public class Student {

     //public Cstud(String name, String ID, int age, int grades){
    public static void main(String[] args) {
        String name,ID;
        int age, grades;
        studs j = new studs();
        int option = 0;
        Scanner input = new Scanner(System.in);
     
        while (option!=6){
            System.out.println("You have 6 options please pick one");
            System.out.println("1.Create Student || 2.display students|| 3.edit student details || 4. Display all students average || 5. Delete Student ||6. Exit ");
            option = input.nextInt();
            input.nextLine();
        switch(option){
            case 1:
                try{
                System.out.println("Please enter the students name");
                name = input.nextLine();
                System.out.println("Please enter the students ID");
                ID = input.nextLine();
                System.out.println("Please enter the students age");
                age = input.nextInt();
                input.nextLine();
                System.out.println("Please enter the students grade");
                grades = input.nextInt();
                 input.nextLine();
                j.addStudent(new Cstud(name,ID,age,grades));
                }catch(InputMismatchException e){
                    System.out.println("Invalid input. Please enter the variables when required string where string and numbers where int");
                }
                break;
            case 2:
                j.listStudents();
                break;
            case 3:
                  j.editStudents();
                  break;
            case 4:
                j.GetAverage();
            case 5:
                System.out.println("Plese enter the name of the student you would like to remove ");
                name = input.nextLine();
                j.removeStudent(name);
                break;
            case 6:
                System.out.println("Goodbyeee!!!!!!");
            default:
                System.out.println("Please enter a number from 1 to 6");
                break;
        }
        }
    }
    
}
