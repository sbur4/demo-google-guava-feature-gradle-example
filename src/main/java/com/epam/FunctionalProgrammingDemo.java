package com.epam;

import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;

import java.util.List;

public class FunctionalProgrammingDemo {

    public static void main(String[] args) {
        ImmutableList<String> names = ImmutableList.of("Abc", "abc", "aAB");

        List<String> filtered = FluentIterable.from(names)
                .filter(name -> name.startsWith("A"))
                .toList();
        System.out.println(filtered);
    }
}
