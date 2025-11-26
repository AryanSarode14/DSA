package Strings;

import java.util.*;

public class playing_with_good_strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.next();

		System.out.println(good_string(str));
	}

	public static int good_string(String str) {
		// TODO Auto-generated method stub
		int count = 0;
		int ans = 0;

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			if (isvowel(ch) == true) {
				count++;
			} else {
				ans = Math.max(ans, count);
				count = 0;
			}
		}

		ans = Math.max(ans, count);
		return ans;
	}

	public static boolean isvowel(char ch) {
		if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
			return true;
		}
		return false;
	}

}
