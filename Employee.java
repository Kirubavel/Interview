package com.example.demo.pojo;

public class Employee extends Student{

    private String department;
    private int age;
    private String sex;
    private Double salary;


    public Employee(String empId, String empName) {
        super(empId, empName);
    }

    public Employee(String empId, String empName, String department, int age, String sex, Double salary) {
        super(empId, empName);
        this.department = department;
        this.age = age;
        this.sex = sex;
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public Double getSalary() {
        return salary;
    }


    public void setSalary(Double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "department='" + department + '\'' +
                ", age=" + age +
                ", sex='" + sex + '\'' +
                ", salary=" + salary +
                '}';
    }
}
