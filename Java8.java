package com.example.demo.java8;

import com.example.demo.pojo.Employee;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Java8 {

    public static void main(String args[]){

        /// Find Non Repeating Characters
        /// approach 1
        String name= "kbfkhbflaifalnfjsbksbu";

        List<Character> list= name.chars().mapToObj(c->(char) c).toList();

        List<Character> ans = list.stream().filter(i-> Collections.frequency(list,i)==1)
                .toList();
        System.out.println(ans);

        /// approach 2

        List<String> ans1= Arrays.stream(name.split(""))
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream().filter(i->i.getValue()==1).map(Map.Entry::getKey).toList();

        System.out.println(ans1);


        ///
        List<Employee> empList = Arrays.asList(
                new Employee("001", "Steve"),
                new Employee("002", "Patty"),
                new Employee("003", "Sarah"),
                new Employee("003", "Sarah"),
                new Employee("004", "sARAH"),
                new Employee("003", "Sarah"));

        empList.stream()
                .collect(Collectors.groupingBy(Employee::getEmpName,
                        () -> new TreeMap<>(String.CASE_INSENSITIVE_ORDER),
                        Collectors.counting()))
                .entrySet()
                .stream()
                .forEach(System.out::println);

        /// finding max repeat number
        int[] intArray ={1, 2, 2, 2, 1, 2, 4, 4, 1, 1, 1, 1, 2};

        Map.Entry<Integer, Long> i = Arrays.stream(intArray).boxed().
                collect(Collectors.groupingBy(Function.identity(),
                Collectors.counting())).entrySet().stream().
                max(Map.Entry.comparingByValue()).get();
        System.out.println(i);

        /// sort and combine given two int arrays

        int[] arr= {2,5,7,2,5,6};
        int[] arr1= {4,9,2,0,1,0};

        List<Integer> combinedList= IntStream.concat(Arrays.stream(arr),Arrays.stream(arr1)).boxed().collect(Collectors.toList());

        List<Integer> sortedList = combinedList.stream().sorted(Comparator.naturalOrder()).toList();

        System.out.println(combinedList);
        System.out.println(sortedList);

        ///sort and combine given two int Lists

        List<Integer> list1 = List.of(2,5,6,3,4,1);
        List<Integer> list2 = List.of(23,55,6,73,4,0);

        List<Integer> sortedStreamList = Arrays.asList(list1,list2).stream().flatMap(List::stream).sorted(Comparator.naturalOrder()).toList();

        System.out.println(sortedStreamList);


        /// print even numbers using streams
        IntStream.rangeClosed(1,100).filter(x->x%2==0).forEach(System.out::println);

    }
}
