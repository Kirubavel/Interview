package com.example.demo.dto;


public class Company implements Comparable<Company>{

    private String name;
    private int age;
    private String location;
    private Double salary;

    public Company(String name, int age, String location, Double salary){
        this.name= name;
        this.age= age;
        this.location= location;
        this.salary= salary;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name= name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    @Override
    public int compareTo(Company o) {

        return this.age - o.age;
    }

    @Override
    public String toString() {
        return "Company{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", location='" + location + '\'' +
                ", salary=" + salary +
                '}';
    }
}
