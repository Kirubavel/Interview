package com.example.demo.java8;

import com.example.demo.pojo.Employee;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeTest {

    public static void main(String[] args) {
        List<Employee> list= new ArrayList<>();

        list.add(new Employee("1","kiruba","Tech",25,"male",50000.00));
        list.add(new Employee("2","ramya","Tech",23,"female",58000.00));
        list.add(new Employee("3","kaviya","HR",27,"female",30000.00));
        list.add(new Employee("4","aariyan","BPO",21,"male",20000.00));
        list.add(new Employee("5","Jose","HR",26,"female",43000.00));

        Map<String, Employee> collect = list.stream().collect
                (Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))
                                , Optional::get)));


        List<Employee> list1 = list.stream().filter(i->i.getSalary()>=50000.00).toList();
        System.out.println(collect);
        System.out.println(list1);

        /// get the top 3 highest salary

        List<Employee> list2 = list.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).limit(3).toList();

        System.out.println(list2);

    }
}
