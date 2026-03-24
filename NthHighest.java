package com.example.demo.java8;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NthHighest {

    public static void main(String[] args) {
        Map<String, Integer> salary = new HashMap<>();

        salary.put("kiruba", 20000);
        salary.put("ramya", 30000);
        salary.put("kaviya", 40000);
        salary.put("visa", 30000);
        salary.put("aariyan", 45000);
        salary.put("jose", 50000);

        System.out.println(getValue(salary,3));
    }
    public static Integer getValue(Map<String, Integer> map, int n){

        return map.entrySet().stream().collect(Collectors.groupingBy(Map.Entry::getValue))
                .entrySet().stream().sorted(Map.Entry.comparingByKey()).toList()
                .get(n-1).getKey();
    }
}
