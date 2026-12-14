package org.example.util;

public class Util {
    /**
     * Converts each word in a string to title case.
     * @param str: The string given
     * @return Gives back the string in tittle case
     */
    public static String toTitleCase(String str) {
        if (str == null) {
            return null;
        }

        String[] words = str.split(" ");
        for (int i = 0; i < words.length; i++) {
            if (words[i].isEmpty()) {
                continue;
            }
            char part1 = words[i].charAt(0);
            String part2 = words[i].substring(1);
            String word = Character.toString(part1).toUpperCase() + part2.toLowerCase();
            words[i] = word;
        }
        return String.join(" ", words);
    }
}