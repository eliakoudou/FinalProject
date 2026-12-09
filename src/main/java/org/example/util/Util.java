package org.example.util;

public class Util {
    public static String toTitleCase(String str) {
        String[] words = str.split(" ");
        int wordIdx = -1;

        for (int i = 0; i < words.length; i++) {
            char part1 =  words[i].charAt(0);
            String part2 =words[i].substring(1);
            String word = Character.toString(part1).toUpperCase() + part2.toLowerCase();
            words[i] = word;
        }
        return String.join(" ", words);
    }
}