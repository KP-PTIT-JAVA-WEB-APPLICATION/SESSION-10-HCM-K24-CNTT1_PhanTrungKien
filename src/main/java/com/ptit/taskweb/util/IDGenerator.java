package com.ptit.taskweb.util;

public class IDGenerator {
    public static String generateID(int id) {
        return String.format("T-%05d", id);
    }
}
