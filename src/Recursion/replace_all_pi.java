package Recursion;

import java.util.*;

public class replace_all_pi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while (t-- > 0) {
			String str = sc.next();
			replace(str, "");

		}
	}

	public static void replace(String str, String ans) {
		if (str.length() == 0) {
			System.out.println(ans);
			return;
		}
		char ch = str.charAt(0);
		if (str.length() >= 1 && ch == 'p' && str.charAt(1) == 'i') {
			replace(str.substring(2), ans + "3.14");
		} else {
			replace(str.substring(1), ans + ch);
		}
	}

}
