package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {
    @Test
    public void test1() {
        StudentService studentService = new StudentService();
        List<Student>lst=studentService.getStudents();
        //assertTrue(lst.isEmpty());
         assertTrue(()->lst.size()==0,"Student list is empty");
    }
    @Test
    public void test2() {
        StudentService studentService = new StudentService();
        Student student1=new Student("rupsa","rishra",1234);
        Student student2=new Student("srija","kon",1234355);
        studentService.addStudent(student1);
        studentService.addStudent(student2);
        List<Student>lst=studentService.getStudents();
        //assertTrue(lst.isEmpty());
        assertEquals(2,lst.size());
        assertEquals("rishra",studentService.getStudents().getFirst().getAddress());
    }
    @Test
    public void test3() {
        StudentService studentService = new StudentService();
        Student student1 = new Student("rupsa", "rishra", 1234);
        Student student2 = new Student("srija", "kon", 1234355);
        Student student3 = new Student("srija", "hind", 355);
        studentService.addStudent(student1);
        studentService.addStudent(student2);
        studentService.addStudent(student3);

        Student ss=studentService.getStudents()
                .stream()
                .filter(w->w.getName().equals("rupsa"))
                .findFirst()
                .orElse(null);

        assertNotNull(ss);
    }
    @Test
    public void test4() {
        int a[]={1,2,3,4,5};
        int x[]=new int[a.length];
        System.arraycopy(a,0,x,0,a.length);
//        for(int i=0;i<a.length;i++)
//            System.out.println(a[i]);
        for(int r:x)
            System.out.println(r);
        assertArrayEquals(x,a);
    }
}