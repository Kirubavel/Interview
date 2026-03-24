package com.example.demo.arrayqns;

public class SubArray {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        int n = arr.length;

        // Loop to pick the starting point
        for (int i = 0; i < n; i++) {
            // Loop to pick the ending point
            for (int j = i; j < n; j++) {
                // Print subarray between current start and end
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }
        }
    }

}

