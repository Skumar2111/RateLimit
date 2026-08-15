package com.corp.rateLimiter;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainRateLimiter {

    public static void main(String[] args) {


        RateLimiter rateLimiter = new RateLimiter(100,1);


        ExecutorService executorService = Executors.newFixedThreadPool(3);

        executorService.submit(() ->
        {
            for(int i = 0 ; i < 10 ; i++) {
                System.out.println("Executing" + i);
                System.out.println(rateLimiter.allow("1"));
            }
        });






    }
}
