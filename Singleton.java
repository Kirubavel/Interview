package com.example.demo.java8;

import com.example.demo.dto.Emp;
import com.example.demo.pojo.Employee;
import com.example.demo.pojo.Student;

public class Singleton {

    private static Singleton instance;

    private Singleton(){
    }

    public static synchronized Singleton getInstance(){

        if(instance == null){
            return new Singleton();
        }
        return instance;
    }

    public static void main(String[] args) {
        String s1 = "name";
        String s4 = "name";
        String s2 = new String("name");
        String s3 = new String("name");

        Student student= new Student("1","kiruba");
        Student student1= new Student("1","kiruba");

        System.out.println(student.equals(student1));
        System.out.println(student== student1);

        System.out.println(s1.equals(s2));
        System.out.println(s1==s4);
        System.out.println(s1== s2);
        System.out.println(s2== s3);

        System.out.println(getInstance().hashCode());
    }
}
