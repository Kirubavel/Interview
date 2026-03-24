package com.example.demo.java8;

import com.example.demo.dto.Company;

import java.util.Comparator;

public class NameComparator implements Comparator<Company> {

    @Override
    public int compare(Company o1, Company o2) {
        return o1.getName().compareTo(o2.getName());
    }
}
