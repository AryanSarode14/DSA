package Strings;

import java.util.*;

public class String_is_Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();

		if (checkpalindrome(s)) {
			System.out.println("true");
		} else {
			System.out.println("false");
		}
	}

	public static boolean checkpalindrome(String s) {
		// TODO Auto-generated method stub
		int i = 0;
		int j = s.length() - 1;
		while (i <= j) {
			if (s.charAt(i) != s.charAt(j)) {

				return false;
			}
			i++;
			j--;
		}

		return true;
	}

}
