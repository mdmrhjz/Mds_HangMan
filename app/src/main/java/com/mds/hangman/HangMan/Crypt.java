package com.mds.hangman.HangMan;

public class Crypt {
    private static String encrypt(String input) {
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char selectedChar = input.charAt(input.length() - 1 - i);
            char newChar;
            if (Character.isUpperCase(selectedChar)) {
                newChar = (char)('A' + (selectedChar - 'A' + 7) % 26);
            }
            else if (Character.isLowerCase(selectedChar)) {
                newChar = (char)('a' + (selectedChar - 'a' + 7) % 26);
            }
            else {
                newChar = selectedChar;
            }
            output.append(newChar);
        }
        return output.toString();
    }

    public static String decrypt(String input) {
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char selectedChar = input.charAt(input.length() - 1 - i);
            char newChar;
            if (Character.isUpperCase(selectedChar)) {
                newChar = (char)('A' + (selectedChar - 'A' - 7 + 26) % 26);
            }
            else if (Character.isLowerCase(selectedChar)) {
                newChar = (char)('a' + (selectedChar - 'a' - 7 + 26) % 26);
            }
            else {
                newChar = selectedChar;
            }
            output.append(newChar);
        }
        return output.toString();
    }
}
