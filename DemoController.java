package com.example.demo.controller;

import com.example.demo.Exception.ErrorMsg;
import com.example.demo.Exception.UserNameNotThereException;
import com.example.demo.dto.Emp;
import com.example.demo.dto.Movie;
import com.example.demo.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@RestController
public class DemoController {

    Logger logger = LoggerFactory.getLogger(DemoController.class);
    @Autowired
    EmployeeService employeeService;

    @PostMapping("/create")
    public ResponseEntity<Emp> create(@RequestBody Emp empData){
        Emp emp= employeeService.saveEmployee(empData);
        logger.info("Employee data saved successfully");
        return new ResponseEntity<>(emp, HttpStatus.CREATED);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@RequestBody Emp empData, @PathVariable("id") Long empId){
        Emp emp= employeeService.updateEmployee(empData, empId);
        logger.info("Employee data updated successfully");
        return ResponseEntity.ok(emp.toString());
    }

    @GetMapping("/getEmployees")
    public ResponseEntity<List<Emp>> getEmployees(){
        List<Emp> emp= employeeService.getEmployee();
        logger.info("Employee data retrieved successfully");
        return ResponseEntity.ok(emp);
    }
    @DeleteMapping("/deleteEmployees")
    public String deleteEmployees(@RequestParam Long empId){
        employeeService.deleteEmployeeById(empId);
        return "Employee data deleted successfully";
    }

    @GetMapping("/getMovie")
    public List<Movie> getMovies(@RequestParam(required = false) String name , @RequestParam(required = false) Long year){

        List<Movie> list = List.of(new Movie("sathya", 1985),new Movie("goat",2024)
                ,new Movie("vikram", 2023),new Movie("thenali", 2005));

        if(ObjectUtils.isEmpty(name)){
            return list.stream().sorted(Comparator.comparing(Movie::getYear)).toList();
        }
        else if(ObjectUtils.isEmpty(year)){
            return list.stream().sorted(Comparator.comparing(Movie::getName)).toList();
        }

        return list;
    }


    @GetMapping("/getExceptionEmployee")
    public String getEmployee(@RequestParam String empId){
        return employeeService.getExceptionEmployee(empId);
    }

    @ExceptionHandler(value = UserNameNotThereException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorMsg errorResponse(UserNameNotThereException ex){
        return new ErrorMsg(HttpStatus.NOT_FOUND.value(),ex.getMessage());
    }
}
