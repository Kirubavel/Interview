package com.example.demo.java8;

import com.example.demo.dto.Company;
import com.example.demo.pojo.Employee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class CompareExample {

    public static void main(String[] args) {

        List<Company> list= new ArrayList<>();
        list.add(new Company("tcs",32,"india",500000.00));
        list.add(new Company("EY",16,"EY",580280.00));
        list.add(new Company("infosys",22,"india",938382.00));
        list.add(new Company("CTS",11,"US",287689.00));
        list.add(new Company("wipro",13,"India",500000.00));
        Collections.sort(list,new NameComparator());

        List<Company> ans= list.stream().sorted(Comparator.comparing(Company::getSalary).reversed()).limit(4).toList();

        System.out.println(list);
    }
}
