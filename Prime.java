package com.example.demo.basicqns;

public class Prime {

    public static void main(String[] args) {
        int n=7;

        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                System.out.println(n+":Not a prime number");
                break;
            }
            else
                System.out.println(n+ ": prime number");
                break;
        }

    }
}
