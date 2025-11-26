package Recursion;

import java.util.*;

public class count_remove_replace_hi_pt2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		System.out.println(count(str));
		remove(str, "");
		replace(str, "");

	}

	public static int count(String str) {
		if (str.length() < 2) {
			return 0;
		}
		int a = 0;
		if(str.startsWith("hit")) {
			a--;
		}
		if (str.startsWith("hi")) {
			a++;
		}
		a += count(str.substring(1));
		return a;
	}

	public static void remove(String str, String ans) {
		if (str.length() == 0) {
			System.out.println(ans);
			return;
		}
		char ch = str.charAt(0);
		if (str.startsWith("hit")) {
			remove(str.substring(3), ans + "hit");
		} else if (str.startsWith("hi")) {
			remove(str.substring(2), ans + "");
		} else {
			remove(str.substring(1), ans + ch);
		}
	}

	public static void replace(String str, String ans) {
		if (str.length() == 0) {
			System.out.println(ans);
			return;
		}
		char ch = str.charAt(0);
		if (str.startsWith("hit")) {
			replace(str.substring(3), ans + "hit");
		} else if (str.startsWith("hi")) {
			replace(str.substring(2), ans + "bye");
		} else {
			replace(str.substring(1), ans + ch);
		}
	}

}
