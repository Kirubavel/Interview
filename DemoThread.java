package com.example.demo.threadqns;

public class DemoThread extends Thread{

    private int c;
    public static void main(String[] args) {
        DemoThread demoThread= new DemoThread();
        demoThread.start();
    }

   public void run(){
       System.out.println("Thread is running");
            try {
                for(int i=0;i<10;i++) {
                    System.out.println("value :" + i);
                    Thread.sleep(3000);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
   }

    public synchronized void inc(){
        c++;
    }

    public synchronized int get(){
        return c;
    }
}
