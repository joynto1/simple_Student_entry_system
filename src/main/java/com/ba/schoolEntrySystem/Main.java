package com.ba.schoolEntrySystem;

import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true){
            System.out.println("\n === School Entry System ===\n");
            System.out.println("\n === 1. Add Student ===\n");
            System.out.println("\n === 2. View Student ===\n");
            System.out.println("\n === 3. Exit ===\n");
            System.out.println("\n === Choose Option ===\n");

            int choice = sc.nextInt();

            if(choice == 1){
                System.out.println("Entry ID");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.println("Entry Name");
                String name = sc.nextLine();

                System.out.println("Entry dept");
                String dept = sc.nextLine();

                Student s = new Student(id,name,dept);
                students.add(s);
                System.out.println("Student Added");

            } else if (choice == 2) {
                System.out.println("\n --- Student List ----\n");
                if (students.isEmpty()){
                 System.out.println("No Student Found");
                }else {
                    for (Student s : students){
                        System.out.println("ID :"+ s.id +"| Name:"+ s.name +"| Dept:"+s.dept);
                    }
                }
            } else if (choice == 3) {
                System.out.println("GoodBye");
                break;
            }
            else {
                System.out.println("Invalid");
            }
        }
    }

}
