package Recursion;

import java.util.Scanner;

public class Recursion_twins {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		count(str);
		System.out.println(a);

	}

	static int a = 0;

	public static void count(String str) {
		if (str.length() < 3) {
			return;
		}

		if (str.charAt(0) == str.charAt(2)) {
			a++;
		}
		count(str.substring(1));
	}

}
