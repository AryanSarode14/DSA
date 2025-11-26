package Recursion;

import java.util.*;

public class Keypad_code {
	static String[] map = { "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wx", "yz" };

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		keypressed(str, "");
		System.out.println();
		System.out.println(count(str, ""));

	}

	public static void keypressed(String str, String ans) {
		if (str.length() == 0) {
			System.out.print(ans+" ");
			return;
		}
		char ch = str.charAt(0);
		int num = ch - '0';
		String press = map[num];
		for (int i = 0; i < press.length(); i++) {
			keypressed(str.substring(1), ans + press.charAt(i));
		}
	}

	public static int count(String str, String ans) {
		int a = 0;
		if (str.length() == 0) {
			return 1;
		}
		char ch = str.charAt(0);
		int num = ch - '0';
		String press = map[num];
		for (int i = 0; i < press.length(); i++) {
			a += count(str.substring(1), ans + press.charAt(i));
		}
		return a;
	}

}
