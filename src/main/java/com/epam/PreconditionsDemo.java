package com.epam;

import com.google.common.base.Preconditions;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;

import java.awt.*;
import java.util.concurrent.TimeUnit;

public class PreconditionsDemo {

    public static void main(String[] args) {
       String s = null;
        doSomething(s);
    }

    public static void doSomething(String input) {
        Preconditions.checkNotNull(input, "Input must not be null"); //NPE
    }
}
