package com.epam;

import com.google.common.base.Charsets;
import com.google.common.io.Files;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class FilesByteStreamsDemo {

    public static void main(String[] args) {
        try {
            List<String> lines = Files.readLines(new File("file"), Charsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
