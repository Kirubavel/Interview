package com.example.demo.service;

import com.example.demo.Exception.UserNameNotThereException;
import com.example.demo.dto.Emp;
import com.example.demo.repository.SqlRepository;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);
    @Autowired
    SqlRepository repository;

    public Emp saveEmployee(Emp emp) {

        logger.info("Date to save in DB :" , emp);
        return repository.save(emp);
    }

    public List<Emp> getEmployee() {
        return repository.findAll();
    }

    public Emp updateEmployee(Emp emp, Long empId) {

        Emp empData = repository.findById(empId).get();

        if(empData != null){
            empData.setDepartment(emp.getDepartment());
            empData.setCountry(emp.getCountry());
            empData.setName(emp.getName());
            repository.save(empData);
        }
        return empData;
    }

    public void deleteEmployeeById(Long empId) {
        repository.deleteById(empId);
    }


    public String getExceptionEmployee(String empId){

        if(empId.equals("1"))
            return "employee data retrieved successfully";
        else
        throw new UserNameNotThereException("employee id not found");


    }
}
