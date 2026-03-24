package com.example.demo.basicqns;

public class Recursion {

    public static void main(String[] args) {
        int ans = printNumbs(0);
        System.out.println(ans);

        String reverseString= reverseString("Kirubakar");
        System.out.println(reverseString);

        int fibanocci = fibanocci(5);
        for (int i = 0; i < 5; i++) {

            System.out.print(fibanocci(i) + " ");
        }
        System.out.println(" = " +fibanocci);
    }

    private static int fibanocci(int i) {

        if(i<=1)
        {
            return i;
        }
        return fibanocci(i-1) + fibanocci(i-2);
    }

    /// print numbers 0- 10 without using loops and inbuild function
    public static int printNumbs(int count){
        if(count>=10){
            return count;
        }
        System.out.println(count);
        return printNumbs(count+1);
    }

    /// reverse a string using recursion
    public static String reverseString(String str){
        if(str==null || str.length()<=1){
            return str;
        }
        System.out.print(str.charAt(str.length() - 1));
        return reverseString(str.substring(0,str.length()-1));
    }
}
