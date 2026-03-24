package com.example.demo.threadqns;

public class ThreadSync {

    public static void main(String[] args) {

        DemoThread demoThread= new DemoThread();
        Thread t1= new Thread(()-> {
            for (int i = 0; i < 1000; i++) {
                demoThread.inc();
            }
        });

        Thread t2= new Thread(()->{
            for(int i=0;i<1000;i++){
                demoThread.inc();
            }
        });

        t1.start();
        t2.start();
        try{
            t1.join();
            t2.join();
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        System.out.println(demoThread.get());

    }


}
