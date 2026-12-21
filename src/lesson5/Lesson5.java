package lesson5;

public class Lesson5 {
    public static int sum(int a, int b) {
        return a + b;
    }

    public static boolean checkEven(int a) {
        if (a % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static int getMaxNumber(int a, int b, int c) {
        if (a > b && a > c) {
            return a;
        } else if (b > a && b > c) {
            return b;
        } else {
            return c;
        }
    }

    public static String toUpperCase(String str) {
        return str.toUpperCase();
    }

    public static int findSymbols(String text, char s) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == s) {
                count++;
            }
        }
        return count;
    }

    public static String joinText(String text1, String text2) {
        return text1 + " " + text2;
    }

    public static boolean isAnagram(String text1, String text2) {
        boolean anagram = true;
        if (text1.length() != text2.length()) {
            anagram = false;
        } else {
            for (int i = 0; i < text1.length(); i++) {
                char t1 = text1.charAt(i);
                int count1 = 0;
                int count2 = 0;
                for (int j = 0; j < text2.length(); j++) {
                    if (t1 == text1.charAt(j)) {
                        count1++;
                    }
                    if (t1 == text2.charAt(j)) {
                        count2++;
                    }
                }
                if (count1 != count2) {
                    anagram = false;
                    break;
                }
            }
        }
        return anagram;
    }

    public static String longestWord(String text1) {
        String longestWord = "";
        String[] longest = text1.split(" ");
        for (int i = 0; i < longest.length; i++) {

            if (longest[i].length() > longestWord.length()) {
                longestWord = longest[i];
            }
        }
        return longestWord;
    }

    public static String symbolCount(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == ' ') {
                continue;
            }
            if (text.indexOf(ch) == i) {
                int count = 1;
                for (int j = i + 1; j < text.length(); j++) {
                    if (text.charAt(j) == ch) {
                        count++;
                    }
                }
                result += ch + " = " + count + "\n";
            }
        }
        return result;
    }
}
