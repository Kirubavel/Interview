package com.example.demo.stringqns;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StringArray {
    public static void main(String[] args) {

    String name= "Kiruba is  a    good boy";
    String[] array = name.split("\\s+");
    StringBuilder sb= new StringBuilder();

    for(int i=array.length -1; i>=0 ; i-- ){
        sb.append(array[i]);
        if(i!=0){
            sb.append(" ");
        }
    }
        System.out.println(sb);

    /// find the duplicate words and their number of occurrences in a string

        String words= "Bread butter jam Bread";

        Arrays.stream(words.split("\\s+")).collect(Collectors.groupingBy(Function.identity()
                        , Collectors.counting())).entrySet().stream().filter(s -> s.getValue() > 1)
                .collect(Collectors.toSet()).forEach(System.out::println);

        /// Convert a string sentence to camelCase
                String input = "anything sentence";
                String[] wordss = input.split("\\s+"); // Split the string by spaces.
                StringBuilder result = new StringBuilder();

                for (String word : wordss) {
                    // Capitalize the first letter and append the rest of the word.
                    result.append(word.substring(0, 1).toUpperCase())
                            .append(word.substring(1));
                }

                System.out.println(result.toString()); // Output: AnythingSentence

        /// counting vowels and consonants
        String str= "sjnbganeAKFLmfnie";
        int vow= 0;
        int con=0;
        Set<Character> set= Set.of('a','e','i','o','u','A','E','I','O','U');
        for(char c: str.toCharArray()){
            if(set.contains(c)){
                vow++;
            }
            else
                con++;
        }
        System.out.println("Vowels: " +vow);
        System.out.println("Consonants: " +con);

        /// program to reverse each word of the string

        String each= "kiruba will be a good leader";

        String[] eachArr= each.split("\\s+");

        int wordsCount = 0;
        StringBuilder sb1= new StringBuilder();
        for(int i=0; i<eachArr.length;i++){
            String s= eachArr[i];
            wordsCount++;
            for(int j=s.length()-1; j>=0 ;j--){
                sb1.append(s.charAt(j));
            }
            sb1.append(" ");
        }
        System.out.println("each reverse word: " + sb1);
        System.out.println("Count of words in given String sentence: " + wordsCount);
    }
}
