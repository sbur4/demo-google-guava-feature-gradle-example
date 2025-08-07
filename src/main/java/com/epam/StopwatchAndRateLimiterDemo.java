package com.epam;

import com.google.common.base.Stopwatch;
import com.google.common.util.concurrent.RateLimiter;

import java.util.concurrent.TimeUnit;

public class StopwatchAndRateLimiterDemo {

    public static void main(String[] args) {

        Stopwatch stopwatch = Stopwatch.createStarted();
        doSomething();
        long elapsedMillis = stopwatch.elapsed(TimeUnit.MILLISECONDS);
        System.out.println(elapsedMillis);

        RateLimiter limiter = RateLimiter.create(5.0); // 5 permits per second
        limiter.acquire(); // throttles if necessary
    }

    private static void doSomething() {
        //
    }
}
