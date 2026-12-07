
package com.badri;

public class Student {

    private final int id;
    private final String name;
    private final String course;

    public Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               " | Name: " + name +
               " | Course: " + course;
    }
}

