package Recursion;

import java.util.*;

public class coin_flip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		coin_flips(n, "");

	}

	public static void coin_flips(int n, String ans) {
		if (n == 0) {
			System.out.println(ans);
			return;
		}
		coin_flips(n - 1, ans + "H");
		coin_flips(n - 1, ans + "T");
	}
}