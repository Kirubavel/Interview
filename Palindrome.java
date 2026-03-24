package com.example.demo.basicqns;

public class Palindrome {

    public static void main(String[] args) {
        int num= 427;
        int sum = 0,r=0;
        int temp=num;

        while(num>0){
            r=num%10; //return remainder
            sum= (sum*10)+r;
            num=num/10; // return quotient
        }
        if(temp==sum){
            System.out.println("its a palindrome");
        }
        else System.out.println("not a palindrome");
    }
}
