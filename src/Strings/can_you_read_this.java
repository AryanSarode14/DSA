package Strings;

import java.util.*;

public class can_you_read_this {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		int b = str.length();
		String a = "";
		a += str.charAt(0);
		for (int i = 1; i < b; i++) {
			if (Character.isUpperCase(str.charAt(i))) {
				System.out.println(a);
				a = "";
				a += str.charAt(i);

			} else {
				a += str.charAt(i);
			}

			if (i == b - 1) {
				System.out.println(a);
			}

		}
	}

}
