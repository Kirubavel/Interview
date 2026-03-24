package com.example.demo.stringqns;

public class LongestSubstring {

    public static void main(String args[]){
        String name= "kirubakarthegreat";

        int ans = 0;

        for(int i=0;i<name.length();i++){
            boolean[] visited= new boolean[256];
            for(int j=i;j<name.length();j++){
                if(visited[name.charAt(j)]==true){
                    break;
                }
                else{
                    ans = Math.max(ans,j-i+1);
                    visited[name.charAt(j)]=true;
                }
            }
        }
        System.out.println(ans);
    }
}
