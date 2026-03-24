package com.example.demo.stringqns;

import java.util.HashMap;
import java.util.Map;

public class KAnagram {
    public static void main(String[] args) {
        String str="silent";
        String str1="lisree";
        int k= 1;

        if(str.length()!=str1.length()){
            System.out.println("not an anagram");
        }

        Map<Character, Long> map= new HashMap<>();
        for(char c: str.toCharArray()){
            map.put(c, map.getOrDefault(c, Long.valueOf(0))+1);
        }
        for(char ch: str1.toCharArray()){
            if(map.getOrDefault(ch, Long.valueOf(0))>0){
                map.put(ch,map.get(ch)-1);
            }
        }
        int count=0;

        for(char ch1: map.keySet()){
            count+= map.get(ch1);
        }
        if(count==k)
            System.out.println("Its an K anagram");
        else{
            System.out.println("Not an K anagram");
        }
    }
}
