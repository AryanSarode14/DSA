package Recursion;

import java.util.*;

public class string_to_integer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		System.out.println(convert(str, 0));

	}

	public static int convert(String str, int ans) {
		if (str.length() == 0) {
			return ans;
		}
		int a = str.charAt(0) - '0';
		return convert(str.substring(1), ans * 10 + a);
	}

}
