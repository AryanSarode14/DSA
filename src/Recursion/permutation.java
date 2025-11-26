package Recursion;

import java.util.*;

public class permutation {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		perm(str, "");

	}

	public static void perm(String str, String ans) {

		if (str.length() == 0) {
				System.out.println(ans);
				return;
			
		}
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			String s1 = str.substring(0, i);
			String s2 = str.substring(i + 1);
			perm(s1 + s2, ans + ch);
		}
	}

}
