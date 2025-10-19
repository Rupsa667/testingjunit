package com.example;

import module java.base;

public class StudentService {
    ArrayList<Student> students = new ArrayList<Student>();
    public List<Student> getStudents() {
        return students;
    }
    public void addStudent(Student student) {
        students.add(student);
    }
}
