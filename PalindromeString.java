package com.example.demo.stringqns;

public class PalindromeString {

    public static void main(String[] args) {

        String name = "madame";
        String reversed= "";
        int n = name.length();
        for (int i = n - 1; i >= 0; i--){
            reversed+= name.charAt(i);
        }

        if(name.equals(reversed)){
            System.out.println("it is palindrome");
        }
        else System.out.println("not a palindrome");
    }
}
