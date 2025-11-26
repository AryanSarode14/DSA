package Recursion;

import java.util.*;

public class Mapped_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.next();

		PossileStrings(str, "");
	}

	private static void PossileStrings(String str, String ans) {
		// TODO Auto-generated method stub
		if (str.length() == 0) {
			System.out.println(ans);
			return;
		}
		char[] alphabet = { 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R',
				'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z' };

		char ch = str.charAt(0);
		int a = Character.getNumericValue(ch);
		if (a > 0 && a <= 26) {
			PossileStrings(str.substring(1), ans + alphabet[a - 1]);
		}
		if (str.length() > 1 && str.charAt(0) != '0') {
			String temp = str.substring(0, 2);
			int b = Integer.parseInt(temp);
			if (b >= 10 && b <= 26) {
				PossileStrings(str.substring(2), ans + alphabet[b - 1]);
			}
		}
	}

}
