package Recursion;

import java.util.*;

public class boardpath {
	public static void main(String args[]) {
		// Your Code Here
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int dice = sc.nextInt();
		printans(n, 0, "", dice);
		System.out.println();
		System.out.println(countans(n, 0, "", dice));
	}

	public static void printans(int n, int curr, String ans, int dice) {
		int a=0;
		if (curr == n) {
			System.out.print(ans + " ");
			return;
		}
		if (curr > n) {
			return;
		}
		for (int i = 1; i <= dice; i++) {
			printans(n, curr + i, ans + i, dice);
		}
	}

	public static int countans(int n, int curr, String ans, int dice) {
		if (curr == n) {
			return 1;
		}
		if (curr > n) {
			return 0;
		}
		int a=0;
		for (int i = 1; i <= dice; i++) {
			a += countans(n, curr + i, ans + i, dice);
		}
		return a;
	}

}
