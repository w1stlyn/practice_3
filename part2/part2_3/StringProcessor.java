package part2.part2_3;

public class StringProcessor {

    private static final String VOWELS = "аеёиоуыэюяaeiouy";

    public static int countVowels(String text) {
        if (text == null) return 0;
        int count = 0;
        String lower = text.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            if (VOWELS.indexOf(lower.charAt(i)) != -1) {
                count++;
            }
        }
        return count;
    }

    public static boolean isPalindrome(String text) {
        if (text == null) return false;
        String s = text.toLowerCase();
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static String reverse(String text) {
        if (text == null) return null;
        char[] chars = text.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            char tmp = chars[left];
            chars[left] = chars[right];
            chars[right] = tmp;
            left++;
            right--;
        }
        return new String(chars);
    }

    public static String findLongestWord(String sentence) {
        if (sentence == null || sentence.isBlank()) return "";
        String longest = "";
        String[] words = sentence.split("[\\s\\p{Punct}]+");
        for (String w : words) {
            if (w.length() > longest.length()) {
                longest = w;
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        String[] samples = {
                "Привет, Java-разработчик!",
                "топот",
                "Madam",
                "hello",
                "А роза упала на лапу Азора",
                "The quick brown fox jumps over the lazy dog"
        };

        for (String s : samples) {
            System.out.println("Строка: \"" + s + "\"");
            System.out.println("  Гласных:        " + countVowels(s));
            System.out.println("  Палиндром:      " + isPalindrome(s));
            System.out.println("  Реверс:         \"" + reverse(s) + "\"");
            System.out.println("  Длиннейшее:     \"" + findLongestWord(s) + "\"");
            System.out.println();
        }
    }
}
