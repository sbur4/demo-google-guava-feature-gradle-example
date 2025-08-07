package com.epam;

import com.google.common.collect.ImmutableList;

public class ImmutableCollectionsDemo {

    public static void main(String[] args) {
        ImmutableList<String> list = ImmutableList.of("a", "b", "c");
        System.out.println(list);
    }
}