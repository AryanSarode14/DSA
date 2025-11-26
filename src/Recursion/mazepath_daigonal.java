package Recursion;

import java.util.*;

public class mazepath_daigonal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int m = sc.nextInt();
		;// row
		int n = sc.nextInt();
		;// col
		printpath(0, 0, n - 1, m - 1, "");
		System.out.println();
		System.out.println(countpath(0, 0, n - 1, m - 1, ""));

	}

	// cc--> current column
	// cr--> current row
	// ec--> end column
	// er--> end row
	public static void printpath(int cc, int cr, int ec, int er, String ans) {
		if (cc == ec && cr == er) {
			System.out.print(ans + " ");
			return;
		}
		if (cc > ec || cr > er) {
			return;
		}
		printpath(cc, cr + 1, ec, er, ans + "V");
		printpath(cc + 1, cr, ec, er, ans + "H");
		printpath(cc + 1, cr + 1, ec, er, ans + "D");
	}

	public static int countpath(int cc, int cr, int ec, int er, String ans) {
		if (cc == ec && cr == er) {
			// System.out.print(ans + " ");
			return 1;
		}
		if (cc > ec || cr > er) {
			return 0;
		}
		int a = countpath(cc, cr + 1, ec, er, ans + "V");
		int b = countpath(cc + 1, cr, ec, er, ans + "H");
		int c = countpath(cc + 1, cr + 1, ec, er, ans + "D");
		return a + b + c;
	}

}
