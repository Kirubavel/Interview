package com.example.demo.companyqns;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MorganStanly {

    public static void main(String[] args) {

        String str= "kbfkhbflaifalnfjsbksbu";
        System.out.println(nonRepeating(str,1));
        System.out.println(findFrequency(str));

        int[] arr= {1,6,3,7,2,8,9,0};
        System.out.println(smallestElement(arr,5));

        String[] str1= {"kiruba", "kaviya","ramya","umbrella","icecream"};
        System.out.println(getString(str1));
    }

    /// Nth non repeating characters
    public static String nonRepeating(String str,int index){
        return Arrays.stream(str.split(""))
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().filter(i->i.getValue()==1).toList().get(index-1).getKey();
    }

    /// Finding frequency of characters without java8
    public static Map<Character, Long> findFrequency(String str){
        Map<Character, Long> map = new HashMap<>();
        for(char c: str.toCharArray()){
            map.put(c,map.getOrDefault(c, Long.valueOf(0))+1);
        }
        return map;
    }

    /// Write a program to find the kth smallest element in an array.

    public static int smallestElement(int[] arr,int i){
        return Arrays.stream(arr).boxed().sorted(Comparator.naturalOrder()).toList()
                .get(i-1);
    }

    public static List<String> getString(String[] str){

        return Arrays.stream(str).max(Comparator.comparing(String::length)).stream().toList();
    }
}
