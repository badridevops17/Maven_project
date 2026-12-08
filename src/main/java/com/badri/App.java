
package com.badri;

import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Badri", "DevOps"));
        students.add(new Student(102, "Ravi", "Java"));
        students.add(new Student(103, "Kiran", "Linux"));
        students.add(new Student(104, "sunil", "python"));

        System.out.println("STUDENT MANAGEMENT SYSTEM");
        System.out.println("--------------------------");

        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("--------------------------");
        System.out.println("Total Students: " + students.size());
        System.out.println("Application Started Successfully!");
    }
}

