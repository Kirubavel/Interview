package com.example.demo.threadqns;

import java.util.concurrent.*;

public class CallableThread implements Callable<Integer> {

    @Override
    public Integer call() throws Exception {
        return Math.min(10,30);
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService ex= Executors.newFixedThreadPool(2);

        Future<Integer> ans= ex.submit(new CallableThread());

        System.out.println(ans.get());
    }
}
