package com.example.demo.pojo;

public class Student {

    private String empId;
    private String empName;

    public Student() {
    }

    public Student(String empId, String empName){
        this.empId= empId;
        this.empName= empName;
    }
    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    @Override
    public String toString() {
        return "Student{" +
                "empId='" + empId + '\'' +
                ", empName='" + empName + '\'' +
                '}';
    }
}
