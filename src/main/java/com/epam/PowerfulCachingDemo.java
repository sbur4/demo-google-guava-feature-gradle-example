//package com.epam;
//
//import com.google.common.cache.CacheBuilder;
//import com.google.common.cache.CacheLoader;
//import com.google.common.cache.LoadingCache;
//
//import java.awt.*;
//import java.util.concurrent.TimeUnit;
//
//public class PowerfulCachingDemo {
//
//    public static void main(String[] args) {
//        LoadingCache<RenderingHints.Key, Value> cache = CacheBuilder.newBuilder()
//                .maximumSize(1000)
//                .expireAfterWrite(10, TimeUnit.MINUTES)
//                .build(new CacheLoader<>() {
//                    public Value load(RenderingHints.Key key) {
//                        return computeValue(key);
//                    }
//                });
//        System.out.println(filtered);
//    }
//}
//
