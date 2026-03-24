package com.example.demo.service;

import com.example.demo.dto.Emp;

import java.util.List;

public interface EmployeeService {

    Emp saveEmployee(Emp emp);

    List<Emp> getEmployee();

    Emp updateEmployee(Emp emp, Long empId);

    void deleteEmployeeById(Long empId);

    String getExceptionEmployee(String empId);
}
