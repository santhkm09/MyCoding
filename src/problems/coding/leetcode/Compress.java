package problems.coding.leetcode;

public class Compress {
    static int compress(char[] chars) {
        int write = 0; // Index to write the compressed result
        int read = 0; // Index to read through the input array
        while (read < chars.length) {
            char currentChar = chars[read];
            int count = 0;

            // Count occurrences of the current character
            while (read < chars.length && chars[read] == currentChar) {
                read++;
                count++;
            }

            // Write the character to the array
            chars[write++] = currentChar;

            // If count > 1, write the count as digits
            if (count > 1) {
                for (char c : String.valueOf(count).toCharArray()) {
                    chars[write++] = c;
                }
            }
        }

        return write; // New length of the compressed array
    }
    public static void main(String[] args) {


        // Example 1
        char[] chars1 = {'a', 'a', 'b', 'b', 'c', 'c', 'c'};
        int len1 =compress(chars1);
        System.out.println("Output: " + len1 + ", Compressed Array: " + java.util.Arrays.toString(java.util.Arrays.copyOf(chars1, len1)));

        // Example 2
        char[] chars2 = {'a'};
        int len2 = compress(chars2);
        System.out.println("Output: " + len2 + ", Compressed Array: " + java.util.Arrays.toString(java.util.Arrays.copyOf(chars2, len2)));

        // Example 3
        char[] chars3 = {'a', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b'};
        int len3 =compress(chars3);
        System.out.println("Output: " + len3 + ", Compressed Array: " + java.util.Arrays.toString(java.util.Arrays.copyOf(chars3, len3)));
        System.out.println(String.valueOf(3));
        System.out.println(String.valueOf(3).toCharArray());
    }
}

