package com.placement.logical;

public class AnagramWithoutPredefined {
    public static void main(String[] args) {

        String s1 = "listen";
        String s2 = "silent";

        if (s1.length() != s2.length()) {
            System.out.println("Not Anagram");
            return;
        }

        for (int i = 0; i < s1.length(); i++) {

            char ch = s1.charAt(i);
            boolean found = false;

            for (int j = 0; j < s2.length(); j++) {
                if (ch == s2.charAt(j)) {
                    s2 = s2.substring(0, j) + '#' + s2.substring(j + 1);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Not Anagram");
                return;
            }
        }

        System.out.println("Anagram");
    }
}