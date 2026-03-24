package com.example.demo.arrayqns;

public class HighestValueInArray {

    public static void main(String[] args) {

        /// find second highest value in an array

        int[] array = {11, 6, 23, 74, 98, 35};

        int first = Integer.MIN_VALUE;
        int second = Integer.MAX_VALUE;
        int third=Integer.MIN_VALUE;

        for(int n: array){
            if(n>first){
                third=second;
                second= first;
                first=n;
            } else if (n>second && n!= first) {
                third=second;
                second = n;
            } else if (n>third && n!= second && n!= first) {

                third= n;
            }
        }
        System.out.println("third highest value : " + third);
    }
}
