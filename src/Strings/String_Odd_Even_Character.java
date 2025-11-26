package Strings;

import java.util.*;

public class String_Odd_Even_Character {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		String ans = "";

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (i % 2 == 0) {
				int a = (int) ch;
				a++;
				ch = (char) a;
				ans += ch;
			} else {
				int a = (int) ch;
				a--;
				ch = (char) a;
				ans += ch;
			}
		}
		System.out.println(ans);
	}

}
