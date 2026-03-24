package com.example.demo.stringqns;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class StringQns {
    public static void main(String[] args) {

        /// return char and their occurances ex: a1b2c5f3
        String str= "ahkjdihedjdj";

        StringBuilder sb= new StringBuilder();
        Map<Character, Long> map= new LinkedHashMap<>();
        for(char c: str.toCharArray()){
            map.put(c,map.getOrDefault(c, Long.valueOf(0))+1);
        }
        for(Map.Entry<Character,Long> m: map.entrySet()){
            sb.append(m.getKey()).append(m.getValue());
        }
        System.out.println(sb);
    }
}
