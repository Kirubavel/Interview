package com.example.demo.arrayqns;

public class ArrayClass {

    public static void main(String[] args) {
        int[] array = {3,8,2,5,9,5,2,6};

        reverseArray(array);
        for(int i: array){
            System.out.print(i+" ");
        }
        System.out.println();
        sortArray(array);

        for(int i: array){
            System.out.print(i+" ");
        }
    }

    private static void reverseArray(int[] array) {
        int n= array.length;
        for(int i=0; i<n/2;i++){

            int temp= array[i];
            array[i]= array[n-i-1];
            array[n-i-1] = temp;
        }
    }
/// Bubble sort
    private static void sortArray(int[] arr){

        int n= arr.length;
        for(int i=0; i<n-1; i++){
            for(int j=0; j<n-i-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]= temp;
                }
            }

        }
    }
}
