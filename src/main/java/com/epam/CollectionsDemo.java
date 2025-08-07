package com.epam;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;

public class CollectionsDemo {

    public static void main(String[] args) {
        Multimap<String, String> multimap = ArrayListMultimap.create();
        multimap.put("key", "value1");
        multimap.put("key", "value2");

        System.out.println(multimap);
    }
}
