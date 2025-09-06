package day8;
public class WithoutUsingStringMethod {
    public static void main(String[] args) {
        String[] strings = {"  hello   ", "world", "JavaProgramming", "example"};

        for (String str : strings) {
            System.out.println("Original string: " + str);

            // 1. Custom length() method
            int length = customLength(str);
            System.out.println("Length: " + length);

            // 2. Custom concat() method
            String concatenated = customConcat(str, "_suffix");
            System.out.println("Concatenated: " + concatenated);

            // 3. Custom trim() method
            String trimmed = customTrim(str);
            System.out.println("Trimmed: " + trimmed);

            // 4. Custom charAt() method
            if (length > 0) {
                char firstChar = customCharAt(str, 0);
                System.out.println("First character: " + firstChar);
            }

            // 5. Custom replace() method
            String replaced = customReplace(str, 'a', 'A');
            System.out.println("Replaced 'a' with 'A': " + replaced);

            // 6. Custom substring() method
            if (length > 3) {
                String substring = customSubstring(str, 1, 4);
                System.out.println("Substring (1, 4): " + substring);
            }

            // 7. Custom toUpperCase() and toLowerCase() methods
            String upperCase = customToUpperCase(str);
            String lowerCase = customToLowerCase(str);
            System.out.println("Uppercase: " + upperCase);
            System.out.println("Lowercase: " + lowerCase);

            // 8. Custom split() method
            String[] splitArray = customSplit(str, 'o');
            System.out.println("Split by 'o':");
            for (String s : splitArray) {
                System.out.println(s);
            }
            System.out.println("---------------------------");
        }
    }

    // Custom length() method
    public static int customLength(String str) {
        int length = 0;
        for (char c : str.toCharArray()) {
            length++;
        }
        return length;
    }

    // Custom concat() method
    public static String customConcat(String str, String suffix) {
        return str + suffix;
    }

    // Custom trim() method
    public static String customTrim(String str) {
        int start = 0;
        int end = str.length() - 1;

        while (start <= end && Character.isWhitespace(str.charAt(start))) {
            start++;
        }
        while (end >= start && Character.isWhitespace(str.charAt(end))) {
            end--;
        }
        return str.substring(start, end + 1);
    }

    // Custom charAt() method
    public static char customCharAt(String str, int index) {
        return str.toCharArray()[index];
    }

    // Custom replace() method
    public static String customReplace(String str, char oldChar, char newChar) {
        char[] chars = str.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == oldChar) {
                chars[i] = newChar;
            }
        }
        return new String(chars);
    }

    // Custom substring() method
    public static String customSubstring(String str, int start, int end) {
        char[] result = new char[end - start];
        for (int i = start; i < end; i++) {
            result[i - start] = str.charAt(i);
        }
        return new String(result);
    }

    // Custom toUpperCase() method
    public static String customToUpperCase(String str) {
        char[] chars = str.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] >= 'a' && chars[i] <= 'z') {
                chars[i] = (char) (chars[i] - 'a' + 'A');
            }
        }
        return new String(chars);
    }

    // Custom toLowerCase() method
    public static String customToLowerCase(String str) {
        char[] chars = str.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] >= 'A' && chars[i] <= 'Z') {
                chars[i] = (char) (chars[i] - 'A' + 'a');
            }
        }
        return new String(chars);
    }

    // Custom split() method
    public static String[] customSplit(String str, char delimiter) {
        int count = 1;
        for (char c : str.toCharArray()) {
            if (c == delimiter) {
                count++;
            }
        }

        String[] result = new String[count];
        StringBuilder sb = new StringBuilder();
        int index = 0;

        for (char c : str.toCharArray()) {
            if (c == delimiter) {
                result[index++] = sb.toString();
                sb = new StringBuilder();
            } else {
                sb.append(c);
            }
        }
        result[index] = sb.toString();
        return result;
    }
}
