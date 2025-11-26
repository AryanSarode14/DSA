package Strings;

import java.util.Scanner;

public class longest_k_unique_char_subs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            String s = sc.next();
            int k = sc.nextInt();
            int result = longestSubstringLength(s, k);
            System.out.println(result);
        }
    }

    static int longestSubstringLength(String s, int k) {
        int n = s.length();
        if (k <= 0 || k > n)
            return -1;

        int[] count = new int[26]; // Assuming input contains only lowercase English letters
        int uniqueCount = 0, start = 0, end = 0, maxLen = 0;

        while (end < n) {
            if (count[s.charAt(end) - 'a'] == 0)
                uniqueCount++;

            count[s.charAt(end) - 'a']++;

            while (uniqueCount > k) {
                count[s.charAt(start) - 'a']--;
                if (count[s.charAt(start) - 'a'] == 0)
                    uniqueCount--;
                start++;
            }

            maxLen = Math.max(maxLen, end - start + 1);
            end++;
        }

        return (uniqueCount == k) ? maxLen : -1;
    }
}
