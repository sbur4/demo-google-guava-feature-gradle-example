package com.epam;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;

public class StringsDemo {

    public static void main(String[] args) {
        String joined = Joiner.on(", ").skipNulls().join("A", null, "B"); // "A, B"
        Iterable<String> split = Splitter.on(',').trimResults().split("a, b, c");
    }
}
