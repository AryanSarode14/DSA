package Recursion;

import java.util.*;

public class generate_paranthesis {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		genpar(n, 0, 0, "");

	}

	public static void genpar(int n, int open, int close, String ans) {
		if (open == n && close == n) {
			System.out.println(ans);
		}
		if (open < n) {
			genpar(n, open + 1, close, ans + "(");
		}
		if (close < open) {
			genpar(n, open, close + 1, ans + ")");
		}
	}
}